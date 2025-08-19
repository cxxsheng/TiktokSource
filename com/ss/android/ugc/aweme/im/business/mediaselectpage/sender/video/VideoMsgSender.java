package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video;

import X.C1744380vNx;
import X.C1744450vO4;
import X.C1744700vOT;
import X.C1744820vOf;
import X.InterfaceC1709990uUU;
import X.InterfaceC579730Mhk;
import X.RunnableC1744890vOm;
import Y.ARunnableS166S0200000_34;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.IInlineManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImVideoCycleCleanSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class VideoMsgSender extends C1744380vNx {
    public static final VideoMsgSender LJFF = new VideoMsgSender();
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;

    static {
        IInlineManager.LIZ.getClass();
        IInlineManager.Companion.LIZ();
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(261));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(258));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(260));
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(259));
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(262));
    }

    public static void LJFF() {
        File[] fileArrListFiles;
        if (((Boolean) ImVideoCycleCleanSettings.LIZJ.getValue()).booleanValue()) {
            IMLog2.LJIIJ(IMModuleTag.INIT, "start checkAndCleanFile video", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJI(jCurrentTimeMillis, (String) LJI.getValue());
            LJI(jCurrentTimeMillis, (String) LJII.getValue());
            LJI(jCurrentTimeMillis, (String) LJIIIIZZ.getValue());
            LJI(jCurrentTimeMillis, (String) LJIIIZ.getValue());
            File file = new File((String) LJIIJ.getValue());
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (ImVideoCycleCleanSettings.LIZ(jCurrentTimeMillis - Long.parseLong((String) StringsKt__StringsKt.split$default((CharSequence) name, new String[]{"."}, false, 0, 6, (Object) null).get(0)), true)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        IMModuleTag iMModuleTag = IMModuleTag.INIT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("delete file ");
                        sb.append(file2.getAbsolutePath());
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    }
                }
            }
        }
    }

    public final void LJIIIIZZ(Message message) {
        C1744450vO4.LJFF.LJIIIZ(message);
        RunnableC1744890vOm runnableC1744890vOm = this.LIZJ.get(C1744820vOf.LJIJJ(message));
        if (runnableC1744890vOm instanceof C1744700vOT) {
            C1744700vOT c1744700vOT = (C1744700vOT) runnableC1744890vOm;
            c1744700vOT.f = null;
            if (c1744700vOT.n > 0.0d) {
                c1744700vOT.h.post(new ARunnableS166S0200000_34(c1744700vOT, null, 0));
            }
        }
    }

    @Override // X.C1744380vNx
    public final C1744820vOf LIZJ(Message message, BaseContent baseContent) {
        if (baseContent instanceof StoryVideoContent) {
            return new C1744700vOT(this.LIZ, (StoryVideoContent) baseContent, message);
        }
        Intrinsics.checkNotNullExpressionValue(null, "obtainUploadItem(...)");
        return null;
    }

    public final void LJ(Message chatMessage, InterfaceC579730Mhk uploadCallback) {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        C1744450vO4 c1744450vO4 = C1744450vO4.LJFF;
        c1744450vO4.getClass();
        c1744450vO4.LJ(chatMessage, uploadCallback);
        RunnableC1744890vOm runnableC1744890vOm = this.LIZJ.get(C1744820vOf.LJIJJ(chatMessage));
        if (runnableC1744890vOm instanceof C1744700vOT) {
            C1744700vOT c1744700vOT = (C1744700vOT) runnableC1744890vOm;
            c1744700vOT.f = uploadCallback;
            if (c1744700vOT.n > 0.0d) {
                c1744700vOT.h.post(new ARunnableS166S0200000_34(c1744700vOT, uploadCallback, 0));
            }
        }
    }

    public static void LJI(long j, String str) throws NumberFormatException {
        File[] fileArrListFiles;
        long jLastModified;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) name, new String[]{"_"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() != 2) {
                    if (j - file2.lastModified() >= ImVideoCycleCleanSettings.LIZIZ().LIZJ() * 3600000) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        IMModuleTag iMModuleTag = IMModuleTag.INIT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ch.kb canDeleteNormalFile delete file ");
                        sb.append(file2.getAbsolutePath());
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    }
                } else {
                    try {
                        jLastModified = Long.parseLong((String) listSplit$default.get(0));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.vid198", "chandcle1fi", "java/lang/Exception", ProfileManager.VERSION);
                        jLastModified = file2.lastModified();
                    }
                    long j2 = j - jLastModified;
                    if (Intrinsics.areEqual(listSplit$default.get(1), ProfileManager.VERSION)) {
                        if (ImVideoCycleCleanSettings.LIZ(j2, true)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            IMLog2.LJIIJ(IMModuleTag.INIT, "delete file " + file2.getAbsolutePath(), null);
                        }
                    } else if (ImVideoCycleCleanSettings.LIZ(j2, false)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        IMLog2.LJIIJ(IMModuleTag.INIT, "delete file " + file2.getAbsolutePath(), null);
                    }
                }
            }
        }
    }

    public static void LJIIIZ(final String str, final VideoParam videoParam, final ImageUploadLogParams imageUploadLogParams, final MsgRefInfoWrapper msgRefInfoWrapper, final InterfaceC1709990uUU interfaceC1709990uUU, final Map map) {
        if (str != null && str.length() != 0 && videoParam != null) {
            final StoryVideoContent storyVideoContent = StoryVideoContent.Companion.obtain(videoParam);
            Intrinsics.checkNotNullParameter(storyVideoContent, "storyVideoContent");
            if (str != null && str.length() != 0) {
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = System.currentTimeMillis();
                if (videoParam.getSendStartTime() > 0) {
                    longRef.element = videoParam.getSendStartTime();
                }
                ImTask.callInBackground("VideoMsgSender_sendEncryptMessage", new Callable() { // from class: X.0MiE
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        VideoMsgSender videoMsgSender = VideoMsgSender.LJFF;
                        String str2 = str;
                        VideoParam videoParam2 = videoParam;
                        StoryVideoContent storyVideoContent2 = storyVideoContent;
                        long j = longRef.element;
                        ImageUploadLogParams imageUploadLogParams2 = imageUploadLogParams;
                        MsgRefInfoWrapper msgRefInfoWrapper2 = msgRefInfoWrapper;
                        InterfaceC1709990uUU interfaceC1709990uUU2 = interfaceC1709990uUU;
                        Map<String, String> map2 = map;
                        videoMsgSender.getClass();
                        VideoMsgSender.LJII(str2, videoParam2, storyVideoContent2, j, imageUploadLogParams2, msgRefInfoWrapper2, interfaceC1709990uUU2, map2);
                        return null;
                    }
                });
            }
        }
    }

    public static void LJII(String sessionId, VideoParam videoParam, StoryVideoContent storyVideoContent, long j, ImageUploadLogParams imageUploadLogParams, MsgRefInfoWrapper msgRefInfoWrapper, InterfaceC1709990uUU interfaceC1709990uUU, Map map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(storyVideoContent, "storyVideoContent");
        C1744450vO4 c1744450vO4 = C1744450vO4.LJFF;
        c1744450vO4.getClass();
        String strLJII = C1744450vO4.LJII(imageUploadLogParams, storyVideoContent, null);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doSendEncryptMessage videoUploadMethod ");
        sb.append(strLJII);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMLog2.LJIIJ(iMModuleTag, "doSendEncryptMessage start new send", null);
        c1744450vO4.getClass();
        C1744450vO4.LJIIJJI(sessionId, videoParam, storyVideoContent, j, imageUploadLogParams, msgRefInfoWrapper, interfaceC1709990uUU, null, null, map, null);
    }
}
