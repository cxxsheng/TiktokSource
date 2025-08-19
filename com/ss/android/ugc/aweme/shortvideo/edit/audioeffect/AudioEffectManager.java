package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect;

import X.C0GU1;
import X.C0S0H;
import X.C0SK6;
import X.C0SKA;
import X.C0SZW;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.effectplatform.DownloadEffectLogger;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchEffectProgressListener;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.FetchModelType;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class AudioEffectManager {
    public static C0GU1 LIZIZ;
    public static final Lazy<AudioEffectManager> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(122));
    public static final Lazy<C0SZW> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(123));

    public static C0SZW LIZLLL() {
        return LIZJ.getValue();
    }

    public static void LIZIZ(final C0SKA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0GU1 c0gu1LIZIZ = C0SK6.LIZIZ();
        if (c0gu1LIZIZ != null) {
            c0gu1LIZIZ.LJII("voicechanger", null, new IFetchFavoriteList() { // from class: X.0SK8
                /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onFailed(com.ss.android.ugc.effectmanager.common.task.ExceptionResult r3) {
                    /*
                        r2 = this;
                        X.0SKA r1 = r1
                        if (r3 == 0) goto Ld
                        r3.getErrorCode()
                        java.lang.String r0 = r3.getMsg()
                        if (r0 != 0) goto Lf
                    Ld:
                        java.lang.String r0 = ""
                    Lf:
                        r1.onFail(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0SK8.onFailed(com.ss.android.ugc.effectmanager.common.task.ExceptionResult):void");
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(FetchFavoriteListResponse fetchFavoriteListResponse) {
                    List<Effect> listEmptyList;
                    FetchFavoriteListResponse fetchFavoriteListResponse2 = fetchFavoriteListResponse;
                    C0SKA c0ska = listener;
                    if (fetchFavoriteListResponse2 == null || (listEmptyList = fetchFavoriteListResponse2.getEffects()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    c0ska.onSuccess(listEmptyList);
                }
            });
        }
    }

    public static boolean LIZ(Effect effect) {
        int iIntValue;
        String effectId;
        Integer intOrNull;
        if (effect != null && (effectId = effect.getEffectId()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(effectId)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue < 0) {
            return true;
        }
        if (effect != null) {
            C0GU1 c0gu1LIZIZ = C0SK6.LIZIZ();
            if ((c0gu1LIZIZ != null && c0gu1LIZIZ.LJIJI(effect)) || effect.getEffectType() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZJ(Effect effect, final C0S0H c0s0h) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C0GU1 c0gu1LIZIZ = C0SK6.LIZIZ();
        if (c0gu1LIZIZ != null) {
            final MobEventFetchEffectProgressListener mobEventFetchEffectProgressListener = new MobEventFetchEffectProgressListener(new IFetchEffectListener() { // from class: X.0S0I
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    C0S0H c0s0h2 = c0s0h;
                    if (c0s0h2 != null) {
                        c0s0h2.onSuccess();
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C0S0H c0s0h2 = c0s0h;
                    if (c0s0h2 != null) {
                        c0s0h2.onFail(e);
                    }
                }
            }, "effect", false);
            c0gu1LIZIZ.fetchEffect(effect, new IEffectDownloadProgressListener(mobEventFetchEffectProgressListener) { // from class: X.0lev
                public final IFetchEffectListener LIZ;
                public long LIZIZ;
                public long LIZJ;

                {
                    this.LIZ = mobEventFetchEffectProgressListener;
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                    this.LIZIZ = System.currentTimeMillis();
                    this.LIZJ = 0L;
                    IFetchEffectListener iFetchEffectListener = this.LIZ;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onStart(effect2);
                    }
                }

                public static JSONObject LIZ(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("tag", "ttlive_sdk");
                        if (jSONObject != null) {
                            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
                            return jSONObject2;
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eff1.mon14", "gefin3ex", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    return jSONObject2;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x008f  */
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(com.ss.android.ugc.effectmanager.effect.model.Effect r15) {
                    /*
                        r14 = this;
                        r7 = r15
                        com.ss.android.ugc.effectmanager.effect.model.Effect r7 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r7
                        android.app.Application r0 = X.C2268221DjV.LIZIZ()
                        boolean r0 = com.bytedance.common.utility.NetworkUtils.isNetworkAvailable(r0)
                        if (r0 == 0) goto Lb6
                        r4 = 1
                        r5 = 0
                        if (r7 == 0) goto L8f
                        java.util.List r1 = r7.getTypes()
                        boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r1)
                        if (r0 != 0) goto L8f
                        java.lang.String r0 = "AR"
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L8f
                        r3 = 1
                    L24:
                        long r10 = java.lang.System.currentTimeMillis()
                        long r0 = r14.LIZIZ
                        long r10 = r10 - r0
                        com.ss.android.ugc.aweme.app.event.EventJsonBuilder r6 = new com.ss.android.ugc.aweme.app.event.EventJsonBuilder
                        r6.<init>()
                        java.lang.String r1 = "type"
                        java.lang.String r0 = java.lang.String.valueOf(r3)
                        r6.addValuePair(r1, r0)
                        X.0Tsv r0 = X.C2268221DjV.LIZ()
                        X.0RSX r0 = r0.LJJLIIIJLJLI()
                        com.google.gson.Gson r1 = r0.getGson()
                        com.ss.android.ugc.effectmanager.common.model.UrlModel r0 = r7.getFileUrl()
                        java.lang.String r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r1, r0)
                        java.lang.String r0 = "url"
                        r6.addValuePair(r0, r1)
                        com.ss.android.ugc.effectmanager.FetchModelType r0 = com.ss.android.ugc.effectmanager.FetchModelType.ORIGIN
                        int r0 = r0.getValue()
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                        java.lang.String r0 = "zip_model"
                        r6.addValuePair(r0, r1)
                        java.lang.String r0 = java.lang.String.valueOf(r10)
                        java.lang.String r2 = "duration"
                        r6.addValuePair(r2, r0)
                        if (r3 == r4) goto L6d
                        r4 = 0
                    L6d:
                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
                        java.lang.String r0 = "isAr"
                        r6.addValuePair(r0, r1)
                        org.json.JSONObject r6 = r6.build()
                        java.lang.String r0 = "sticker_download_error_rate"
                        com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJIIIZ(r5, r0, r6)
                        X.0IOy r1 = new X.0IOy
                        r1.<init>()
                        java.lang.String r0 = "type_av_sticker_download_time"
                        com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJIIJ(r0, r1)
                        r0 = 0
                        org.json.JSONObject r0 = LIZ(r0)
                        goto L91
                    L8f:
                        r3 = 0
                        goto L24
                    L91:
                        java.lang.String r1 = "ttlive_download_sticker_all"
                        org.json.JSONObject r0 = r0.put(r2, r10)     // Catch: org.json.JSONException -> L9b
                        com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJIIIZ(r5, r1, r0)     // Catch: org.json.JSONException -> L9b
                        goto Laa
                    L9b:
                        r4 = move-exception
                        java.lang.String r3 = "org/json/JSONException"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.eff1.mon14"
                        java.lang.String r0 = "osu"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                    Laa:
                        java.lang.String r0 = "audio_effect_download_rate"
                        com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJIIIZ(r5, r0, r6)
                        long r8 = r14.LIZJ
                        r12 = 0
                        r13 = 0
                        com.ss.android.ugc.aweme.effectplatform.DownloadEffectLogger.LIZ(r7, r8, r10, r12, r13)
                    Lb6:
                        com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener r0 = r14.LIZ
                        if (r0 == 0) goto Lbd
                        r0.onSuccess(r7)
                    Lbd:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1370500lev.onSuccess(java.lang.Object):void");
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult exceptionResult) {
                    Object stackTrace;
                    String effectId;
                    if (NetworkUtils.isNetworkAvailable(C2268221DjV.LIZIZ())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(exceptionResult.getMsg());
                        String json = "";
                        if (exceptionResult.getErrorCode() != -1) {
                            stackTrace = "";
                        } else {
                            stackTrace = exceptionResult.getException().getStackTrace();
                        }
                        sb.append(stackTrace);
                        String strRelease = StringBuilderCache.release(sb);
                        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                        if (effect2 == null) {
                            effectId = "";
                        } else {
                            effectId = effect2.getEffectId();
                        }
                        eventJsonBuilder.addValuePair("sticker_id", effectId);
                        eventJsonBuilder.addValuePair("errorCode", String.valueOf(exceptionResult.getErrorCode()));
                        eventJsonBuilder.addValuePair("errorMsg", strRelease);
                        eventJsonBuilder.addValuePair("zip_model", Integer.valueOf(FetchModelType.ORIGIN.getValue()));
                        if (effect2 != null) {
                            json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), effect2.getFileUrl());
                        }
                        eventJsonBuilder.addValuePair("url", json);
                        JSONObject jSONObjectBuild = eventJsonBuilder.build();
                        CreativeMonitorExperiment.LJIIIZ(1, "sticker_download_error_rate", jSONObjectBuild);
                        EventJsonBuilder eventJsonBuilder2 = new EventJsonBuilder();
                        eventJsonBuilder2.addValuePair("error_code", Integer.valueOf(exceptionResult.getErrorCode()));
                        eventJsonBuilder2.addValuePair("error_msg", strRelease);
                        JSONObject jSONObjectBuild2 = eventJsonBuilder2.build();
                        CreativeMonitorExperiment.LJIIIZ(1, "ttlive_download_sticker_all", LIZ(jSONObjectBuild2));
                        CreativeMonitorExperiment.LJIIIZ(1, "ttlive_download_sticker_error", jSONObjectBuild2);
                        CreativeMonitorExperiment.LJIIIZ(1, "audio_effect_download_rate", jSONObjectBuild);
                    }
                    DownloadEffectLogger.LIZ(effect2, this.LIZJ, System.currentTimeMillis() - this.LIZIZ, -1, exceptionResult);
                    IFetchEffectListener iFetchEffectListener = this.LIZ;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onFail(effect2, exceptionResult);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect2, int i, long j) {
                    if (this.LIZJ == 0) {
                        this.LIZJ = j;
                        DownloadEffectLogger.LIZIZ(effect2, j);
                    }
                    IFetchEffectListener iFetchEffectListener = this.LIZ;
                    if (iFetchEffectListener instanceof IEffectDownloadProgressListener) {
                        ((IEffectDownloadProgressListener) iFetchEffectListener).onProgress(effect2, i, j);
                    }
                }
            });
        }
    }

    public static void LJ(String str, boolean z, IModFavoriteList listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (str == null) {
            return;
        }
        List effectIds = CollectionsKt__CollectionsJVMKt.listOf(str);
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        C0GU1 c0gu1LIZIZ = C0SK6.LIZIZ();
        if (c0gu1LIZIZ != null) {
            c0gu1LIZIZ.LJIIIZ(listener, "voicechanger", effectIds, z);
        }
    }
}
