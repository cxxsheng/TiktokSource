package com.ss.android.ugc.aweme.wavepublish.normal;

import X.AbstractC745160T4t;
import X.AbstractC745520T6d;
import X.C03BV;
import X.C0GHI;
import X.C0T40;
import X.C0T41;
import X.C0T42;
import X.C0T4S;
import X.C0T4Z;
import X.C0T5F;
import X.C0T5H;
import X.C0T5I;
import X.C0T5N;
import X.C0T5O;
import X.C0T6T;
import X.C0T6Y;
import X.C0TEP;
import X.C1G59;
import X.C470910IRy;
import X.C704590Rde;
import X.C744950T3y;
import X.C744990T4c;
import X.C745140T4r;
import X.InterfaceC744940T3x;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.bduploader.UploadEventManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class UploadSDKCustomReporter extends C0T6T {
    public final Object LJ;
    public C0T41 LJFF;
    public C744950T3y LJI;
    public C0T5N LJII;
    public C745140T4r LJIIIIZZ;
    public PublishModel LJIIIZ;
    public C0T5H LJIIJ;
    public C0T40 LJIIJJI;

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    public /* synthetic */ UploadSDKCustomReporter() {
        this(PublishNodeTag.UPLOAD);
    }

    public UploadSDKCustomReporter(Object obj) {
        super(null, obj, 2);
        this.LJ = obj;
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0T40)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T40)) {
            next = null;
        }
        C0T40 c0t40 = (C0T40) next;
        this.LJIIJJI = c0t40;
        if (C744990T4c.LIZJ(c0t40, this.LJ)) {
            return;
        }
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0T41)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0T41)) {
            next2 = null;
        }
        this.LJFF = (C0T41) next2;
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof C744950T3y)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C744950T3y)) {
            next3 = null;
        }
        this.LJI = (C744950T3y) next3;
        Iterator<T> it4 = args.LIZ.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next4 = it4.next();
            if (next4 instanceof PublishModel) {
                if (next4 != null) {
                    this.LJIIIZ = (PublishModel) next4;
                    Iterator<T> it5 = args.LIZ.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        Object next5 = it5.next();
                        if (next5 instanceof C0T5N) {
                            if (next5 != null) {
                                this.LJII = (C0T5N) next5;
                                Iterator<T> it6 = args.LIZ.iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        break;
                                    }
                                    Object next6 = it6.next();
                                    if (next6 instanceof C745140T4r) {
                                        if (next6 != null) {
                                            this.LJIIIIZZ = (C745140T4r) next6;
                                            C745140T4r c745140T4r = this.LJIIIIZZ;
                                            if (c745140T4r == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("publishId");
                                                c745140T4r = null;
                                            }
                                            String str = c745140T4r.LIZ;
                                            PublishModel publishModel = this.LJIIIZ;
                                            if (publishModel == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("publishModel");
                                                publishModel = null;
                                            }
                                            String shootWay = publishModel.getShootWay();
                                            PublishModel publishModel2 = this.LJIIIZ;
                                            if (publishModel2 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("publishModel");
                                                publishModel2 = null;
                                            }
                                            publishModel2.isRetry();
                                            if (this.LJII == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
                                            }
                                            this.LJIIJ = new C0T5H(str, shootWay);
                                            return;
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
    }

    public final void LJFF(String str, C0T4S c0t4s) throws JSONException {
        VideoPublishEditModel videoPublishEditModel;
        CreationData creationData;
        SynthetiseResult synthetiseResult;
        JSONObject jSONObject;
        String strLJIIJ;
        long j;
        long syntheticStartMs;
        long syntheticEndMs;
        long j2;
        long j3;
        C0T41 c0t41 = this.LJFF;
        if (c0t41 != null) {
            videoPublishEditModel = c0t41.LIZ;
        } else {
            videoPublishEditModel = null;
        }
        C744950T3y c744950T3y = this.LJI;
        if (c744950T3y != null) {
            creationData = c744950T3y.LIZ;
        } else {
            creationData = null;
        }
        InterfaceC744940T3x interfaceC744940T3xLIZIZ = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
        JSONArray jSONArrayPopAllEvents = UploadEventManager.instance.popAllEvents();
        if (jSONArrayPopAllEvents != null) {
            C0T5F c0t5f = C0T5F.LIZIZ;
            c0t5f.getClass();
            ArrayList arrayList = new ArrayList(c0t5f.LIZ);
            c0t5f.LIZ.clear();
            Object obj = ((LinkedHashMap) this.LIZIZ).get(PublishNodeTag.COMPILE);
            if (obj instanceof SynthetiseResult) {
                synthetiseResult = (SynthetiseResult) obj;
            } else {
                synthetiseResult = null;
            }
            int length = jSONArrayPopAllEvents.length();
            for (int i = 0; i < length; i++) {
                try {
                    jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayPopAllEvents, i);
                    jSONObject.put("aweme_sdkextra", arrayList);
                    if (interfaceC744940T3xLIZIZ.getEditContextModel().getOriginal() == 0) {
                        strLJIIJ = C704590Rde.LJI();
                    } else {
                        strLJIIJ = C704590Rde.LJIIJ();
                    }
                    jSONObject.put("aweme_video_resolution", strLJIIJ);
                    PublishModel publishModel = this.LJIIIZ;
                    if (publishModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("publishModel");
                        publishModel = null;
                    }
                    jSONObject.put("aweme_video_type", publishModel.getPublishType());
                    PublishModel publishModel2 = this.LJIIIZ;
                    if (publishModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("publishModel");
                        publishModel2 = null;
                    }
                    jSONObject.put("aweme_upload_type", publishModel2.getUploadType());
                    C0T5N c0t5n = this.LJII;
                    if (c0t5n == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
                        c0t5n = null;
                    }
                    jSONObject.put("aweme_click_publish", c0t5n.LIZ);
                    C745140T4r c745140T4r = this.LJIIIIZZ;
                    if (c745140T4r == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("publishId");
                        c745140T4r = null;
                    }
                    jSONObject.put("aweme_publish_id", c745140T4r.LIZ);
                    jSONObject.put("aweme_parallel_log", str);
                    jSONObject.put("aweme_upload_speed", interfaceC744940T3xLIZIZ.wr().getSpeed());
                    jSONObject.put("aweme_speed_start", interfaceC744940T3xLIZIZ.wr().getStartTime());
                    jSONObject.put("aweme_speed_end", interfaceC744940T3xLIZIZ.wr().getEndTime());
                    j = -1;
                    if (synthetiseResult != null) {
                        syntheticStartMs = synthetiseResult.getSyntheticStartMs();
                    } else {
                        syntheticStartMs = -1;
                    }
                } catch (JSONException e) {
                    e = e;
                }
                try {
                    jSONObject.put("aweme_synthetic_start", syntheticStartMs);
                    if (synthetiseResult != null) {
                        syntheticEndMs = synthetiseResult.getSyntheticEndMs();
                    } else {
                        syntheticEndMs = -1;
                    }
                    jSONObject.put("aweme_synthetic_end", syntheticEndMs);
                    if (c0t4s != null) {
                        j2 = c0t4s.LIZIZ;
                    } else {
                        j2 = -1;
                    }
                    jSONObject.put("aweme_upload_wait_ms", j2);
                    if (c0t4s != null) {
                        j3 = c0t4s.LIZJ;
                    } else {
                        j3 = -1;
                    }
                    jSONObject.put("aweme_upload_offset_size_when_synthetic_end", j3);
                    if (c0t4s != null) {
                        j = c0t4s.LIZLLL;
                    }
                    jSONObject.put("aweme_to_upload_size_when_synthetic_end", j);
                    C1G59.LJIILIIL(C0GHI.LIZIZ, "UploaderEventV1 content:" + jSONObject);
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3(jSONObject.get("event").toString(), jSONObject, "com.ss.android.ugc.aweme.wavepublish.normal.UploadSDKCustomReporter", "com.ss.android.ugc.aweme.wavepublish.normal.UploadSDKCustomReporter", "uploadLog", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/wavepublish/UploadTaskResult$ProcessData;)V", "0");
                } catch (JSONException e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.nor.upl16", "upl", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    @Override // X.C0T6T
    public void onOtherEvent(Object sourceTag, C0T5O happenTime, AbstractC745520T6d event) throws JSONException {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C0T6Y) {
            LJFF(C470910IRy.LIZIZ.LIZ().toString(), null);
        }
    }

    @Override // X.C0T6T
    public void onCustomEvent(Object sourceTag, C0T5O happenTime, Object info) throws JSONException {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        Intrinsics.checkNotNullParameter(info, "info");
        C0T5H c0t5h = null;
        PublishModel publishModel = null;
        if (info instanceof C0T5I) {
            JSONObject jSONObject = ((C0T5I) info).LIZ;
            String strOptString = jSONObject.optString("event", "");
            if (!TextUtils.isEmpty(strOptString)) {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "UploaderEventV2 name:" + strOptString + " content:" + jSONObject);
                try {
                    PublishModel publishModel2 = this.LJIIIZ;
                    if (publishModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("publishModel");
                        publishModel2 = null;
                    }
                    jSONObject.put("aweme_video_type", publishModel2.getPublishType());
                    PublishModel publishModel3 = this.LJIIIZ;
                    if (publishModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("publishModel");
                    } else {
                        publishModel = publishModel3;
                    }
                    jSONObject.put("aweme_upload_type", publishModel.getUploadType());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.nor.upl16", "ocuse", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                Intrinsics.checkNotNull(strOptString);
                CreativeMonitorExperiment.LJII(strOptString, new ALambdaS896S0100000_12(jSONObject, 1111));
                return;
            }
            return;
        }
        if (info instanceof C03BV) {
            C03BV c03bv = (C03BV) info;
            if (c03bv.LIZ == 100) {
                C0T5H c0t5h2 = this.LJIIJ;
                if (c0t5h2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uploadingStatusReporter");
                } else {
                    c0t5h = c0t5h2;
                }
                int i = c03bv.LIZIZ;
                String str = c03bv.LIZJ;
                if (c0t5h.LIZIZ > 0 && str != null && str.length() != 0) {
                    if (c0t5h.LIZ.size() >= 20) {
                        c0t5h.LIZ.poll();
                    }
                    ConcurrentLinkedQueue<String> concurrentLinkedQueue = c0t5h.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(i);
                    sb.append("][");
                    sb.append(System.currentTimeMillis());
                    sb.append(']');
                    sb.append(str);
                    concurrentLinkedQueue.offer(StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) throws JSONException {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        LJFF(C470910IRy.LIZIZ.LIZ().toString(), null);
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        if (C744990T4c.LIZJ(this.LJIIJJI, this.LJ)) {
            return;
        }
        PublishModel publishModel = this.LJIIIZ;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        BaseShortVideoContext editModel = publishModel.getEditModel();
        if ((!(editModel instanceof VideoPublishEditModel) || !Intrinsics.areEqual(((VideoPublishEditModel) editModel).isFromAppletPublish, Boolean.TRUE)) && ((!(editModel instanceof CreationData) || !((CreationData) editModel).getMiddleVideoModel().isFromAppletPublish()) && !(obj instanceof VideoCreation))) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.UploadTaskResult");
            LJFF("", ((C0T4Z) obj).LIZIZ);
        } else {
            LJFF("", null);
        }
    }
}
