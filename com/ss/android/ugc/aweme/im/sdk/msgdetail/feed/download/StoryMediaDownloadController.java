package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.download;

import X.C0KV4;
import X.C0KV7;
import X.C1752010vaG;
import X.C1754270vdu;
import X.C20437814rN;
import X.InterfaceC1746090vQi;
import X.InterfaceC20452714tm;
import android.view.View;
import bolts.Task;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMediaVideoOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.download.StoryMediaDownloadController;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.widget.OriginMediaView;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StoryMediaDownloadController implements C0KV7 {
    public static final ConcurrentHashMap<String, Pair<String, Integer>> LJI = new ConcurrentHashMap<>();
    public final View LIZ;
    public boolean LIZIZ;
    public Message LIZJ;
    public BaseContent LIZLLL;
    public InterfaceC1746090vQi LJ;
    public OriginMediaView LJFF;

    static {
        if (ImMediaVideoOptExperiment.LIZ()) {
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "registerAccountChangeCallback start", null);
            C20437814rN.LIZ().LIZ(new InterfaceC20452714tm() { // from class: X.0vQg
                @Override // X.InterfaceC20452714tm
                public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "registerAccountChangeCallback cancelDownloadingMedia start", null);
                    ConcurrentHashMap<String, Pair<String, Integer>> concurrentHashMap = StoryMediaDownloadController.LJI;
                    if (ImMediaVideoOptExperiment.LIZ()) {
                        Task.callInBackground(new Callable() { // from class: X.0JjD
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                try {
                                    IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "cancelDownloadingMedia start", null);
                                    Collection<Pair<String, Integer>> collectionValues = StoryMediaDownloadController.LJI.values();
                                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj : collectionValues) {
                                        if (((Number) ((Pair) obj).getSecond()).intValue() >= 0) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        Pair pair = (Pair) it.next();
                                        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("cancelDownloadingMedia downloadUrl ");
                                        sb.append(pair);
                                        sb.append(".first");
                                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                        String str = C0KV4.LIZ;
                                        String str2 = (String) pair.getFirst();
                                        if (str2 != null) {
                                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                            int downloadId = platformAbility.getDownload().getDownloadId(str2, C0KV4.LIZIZ);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("cancel taskId ");
                                            sb2.append(downloadId);
                                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                                            platformAbility.getDownload().cancel(downloadId);
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.do.StoryMediaDownloadController$Companion$cancelDownloadingMedia$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("cancelDownloadingMedia ");
                                    sb3.append(e);
                                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("cancelDownloadingMedia ");
                                    sb4.append(e);
                                    C559630LqQ.LJFF(StringBuilderCache.release(sb4), false, false, false, 14);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            });
        }
    }

    public final String LIZLLL(String str) {
        String uuid;
        StringBuilder sb = StringBuilderCache.get();
        Message message = this.LIZJ;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public StoryMediaDownloadController(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        Message message = this.LIZJ;
        BaseContent baseContent = null;
        if (message != null) {
            Object contentObj = message.getContentObj();
            baseContent = (BaseContent) (((contentObj == null && (contentObj = C1754270vdu.LIZIZ().LJLIL(message, true)) == null) || (contentObj instanceof BaseContent)) ? contentObj : null);
        }
        this.LIZLLL = baseContent;
        this.LJFF = new OriginMediaView(rootView, new ALambdaS865S0100000_34(this, 932), new ALambdaS865S0100000_34(this, 933));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0KV9 LJFF(java.lang.String r9) {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r8.LIZLLL
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent
            r5 = 0
            r3 = 1
            if (r0 == 0) goto Lac
            X.0KV2 r2 = new X.0KV2
            r2.<init>()
            r1 = 1
        Le:
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r7.<init>(r2, r0)
            java.lang.Object r0 = r7.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La8
            java.lang.String r6 = ".mp4"
        L25:
            X.0KV9 r4 = new X.0KV9
            r4.<init>()
            r4.LIZJ = r9
            java.lang.String r0 = ""
            r4.LJ = r0
            r4.LJFF = r3
            com.bytedance.im.core.model.Message r0 = r8.LIZJ
            if (r0 == 0) goto La6
            java.lang.String r0 = r0.getUuid()
        L3a:
            r4.LIZLLL = r0
            com.bytedance.im.core.model.Message r2 = r8.LIZJ
            if (r2 == 0) goto La4
            java.lang.Object r1 = r2.getContentObj()
            if (r1 != 0) goto L50
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r0.LJLIL(r2, r3)
            if (r1 == 0) goto L55
        L50:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
            if (r0 != 0) goto L55
            r1 = r5
        L55:
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r1
        L57:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent) r1
            com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent r0 = r1.getVideo()
            if (r0 == 0) goto La2
            java.lang.String r3 = r0.getSecretKey()
        L67:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_MEDIA
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getSecretKey "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r5)
            r4.LIZIZ = r3
            java.lang.Object r0 = r7.getFirst()
            X.0KV3 r0 = (X.C0KV3) r0
            r4.LJIIIIZZ = r0
            com.bytedance.im.core.model.Message r0 = r8.LIZJ
            if (r0 == 0) goto L8e
            java.lang.String r5 = X.C1752010vaG.LIZLLL(r0, r6)
        L8e:
            r4.LJII = r5
            return r4
        L91:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent
            if (r0 == 0) goto La2
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            java.lang.String r3 = r0.getSecretKey(r9)
            goto L67
        La2:
            r3 = r5
            goto L67
        La4:
            r1 = r5
            goto L57
        La6:
            r0 = r5
            goto L3a
        La8:
            java.lang.String r6 = ".jpg"
            goto L25
        Lac:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent
            r1 = 0
            if (r0 == 0) goto Lb8
            X.0KV1 r2 = new X.0KV1
            r2.<init>()
            goto Le
        Lb8:
            r2 = r5
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.download.StoryMediaDownloadController.LJFF(java.lang.String):X.0KV9");
    }

    @Override // X.C0KV7
    public final void LIZ(String downloadUrl, String str) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart uniqueId ");
        sb.append(str);
        sb.append(" downloadUrl ");
        sb.append(downloadUrl);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LJI(0, downloadUrl);
        OriginMediaView originMediaView = this.LJFF;
        if (originMediaView != null) {
            originMediaView.LIZLLL(0);
        }
    }

    public final boolean LJ(String str, String str2) {
        String strLIZJ;
        Message message = this.LIZJ;
        String uuid = null;
        if (message != null) {
            strLIZJ = C1752010vaG.LIZJ(message);
        } else {
            strLIZJ = null;
        }
        if (Intrinsics.areEqual(strLIZJ, str)) {
            Message message2 = this.LIZJ;
            if (message2 != null) {
                uuid = message2.getUuid();
            }
            if (Intrinsics.areEqual(uuid, str2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZJ(double d, String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "im_item_play_page");
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        BaseContent baseContent = this.LIZLLL;
        if (baseContent instanceof StoryPictureContent) {
            str2 = "pic";
        } else if (baseContent instanceof StoryVideoContent) {
            str2 = UGCMonitor.TYPE_VIDEO;
        } else {
            str2 = "unknown";
        }
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.MESSAGE_TYPE, str2);
        eventMapBuilderNewBuilder.appendParam("file_size", Double.valueOf(d));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_click_full_image", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.download.StoryMediaDownloadController", "com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.download.StoryMediaDownloadController", "addOriginBtnClickPoint", "(Ljava/lang/String;D)V", "0");
    }

    public final void LJI(int i, String str) {
        int iIntValue;
        ConcurrentHashMap<String, Pair<String, Integer>> concurrentHashMap = LJI;
        Pair<String, Integer> pair = concurrentHashMap.get(LIZLLL(str));
        if (pair != null) {
            iIntValue = pair.getSecond().intValue();
            if (iIntValue >= 3) {
                return;
            }
        } else {
            iIntValue = -1;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setState ");
        sb.append(iIntValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        concurrentHashMap.put(LIZLLL(str), new Pair<>(str, Integer.valueOf(i)));
    }

    @Override // X.C0KV7
    public final void onFail(String downloadUrl, String str) {
        Pair<String, Integer> pair;
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        LJI(2, downloadUrl);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFail uniqueId ");
        sb.append(str);
        sb.append(" downloadUrl ");
        sb.append(downloadUrl);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (LJ(downloadUrl, str) && ((pair = LJI.get(LIZLLL(downloadUrl))) == null || pair.getSecond().intValue() < 3)) {
            OriginMediaView originMediaView = this.LJFF;
            if (originMediaView != null) {
                originMediaView.LIZIZ();
            }
            NoticeSessionUtilsKt.runOnMain(this, AFLambdaS332S0000000_34.get$arr$(671));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(downloadUrl);
        String key = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(key, "key");
        LJI.remove(key);
    }

    @Override // X.C0KV7
    public final void onPause(String downloadUrl, String str) {
        OriginMediaView originMediaView;
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        LJI(1, downloadUrl);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause uniqueId ");
        sb.append(str);
        sb.append(" downloadUrl ");
        sb.append(downloadUrl);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (LJ(downloadUrl, str)) {
            Pair<String, Integer> pair = LJI.get(LIZLLL(downloadUrl));
            if ((pair == null || pair.getSecond().intValue() < 3) && (originMediaView = this.LJFF) != null) {
                originMediaView.LIZIZ();
            }
        }
    }

    @Override // X.C0KV7
    public final void onSuccess(String downloadUrl, String str) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess uniqueId ");
        sb.append(str);
        sb.append(" downloadUrl ");
        sb.append(downloadUrl);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LJI(3, downloadUrl);
        if (LJ(downloadUrl, str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("downloadSuc uniqueId ");
            sb2.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            InterfaceC1746090vQi interfaceC1746090vQi = this.LJ;
            if (interfaceC1746090vQi != null) {
                interfaceC1746090vQi.LIZIZ(downloadUrl, str);
            }
            OriginMediaView originMediaView = this.LJFF;
            if (originMediaView != null) {
                originMediaView.LIZ();
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append(downloadUrl);
        String key = StringBuilderCache.release(sb3);
        Intrinsics.checkNotNullParameter(key, "key");
        LJI.remove(key);
    }

    @Override // X.C0KV7
    public final void LIZIZ(int i, String downloadUrl, String str) {
        OriginMediaView originMediaView;
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        boolean zLIZIZ = C0KV4.LIZIZ(downloadUrl);
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgress downloading ");
        sb.append(zLIZIZ);
        log.d("ch-test", StringBuilderCache.release(sb));
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onProgress uniqueId ");
        sb2.append(str);
        sb2.append(' ');
        sb2.append(i);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        if (LJ(downloadUrl, str) && (originMediaView = this.LJFF) != null) {
            originMediaView.LIZLLL(i);
        }
    }
}
