package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.storyvideo;

import X.C1847130y3g;
import X.C1847140y3h;
import X.C579520MhP;
import X.C580240MiZ;
import X.InterfaceC2397151Ily;
import android.text.TextUtils;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.PipeLineBackendPipeLine3;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadStoryVideoSlice implements SendSliceFactory<StoryVideoContent> {
    public static volatile UploadStoryVideoSlice LIZ;

    public static UploadStoryVideoSlice LJ() {
        if (LIZ == null) {
            synchronized (UploadStoryVideoSlice.class) {
                if (LIZ == null) {
                    LIZ = new UploadStoryVideoSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<StoryVideoContent>, C579520MhP<StoryVideoContent>> LIZLLL() {
        C1847140y3h first = C1847140y3h.LIZ;
        Intrinsics.checkNotNull(first, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent>, com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent>>");
        C580240MiZ backend = new MonitorPipeLine<C579520MhP<StoryVideoContent>, C579520MhP<StoryVideoContent>>() { // from class: X.0MiZ
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final String LIZIZ() {
                return "upload_video";
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<StoryVideoContent>> LIZLLL(C579520MhP<StoryVideoContent> c579520MhP, C1847130y3g shareContext) {
                C579520MhP<StoryVideoContent> input = c579520MhP;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                Iterator it = ((ArrayList) C1748520vUd.LJ(shareContext.LJ)).iterator();
                while (it.hasNext()) {
                    C1754270vdu.LIZIZ().LJJIJIIJIL((String) it.next(), (StoryVideoContent) input.LIZ, shareContext.LIZ, input.LIZIZ);
                }
                Observable<C579520MhP<StoryVideoContent>> observableJust = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
        MonitorPipeLine<C579520MhP<StoryVideoContent>, C579520MhP<StoryVideoContent>> monitorPipeLine = new MonitorPipeLine<C579520MhP<StoryVideoContent>, C579520MhP<StoryVideoContent>>() { // from class: X.0Mia
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<StoryVideoContent>> LIZLLL(C579520MhP<StoryVideoContent> c579520MhP, C1847130y3g shareContext) {
                C579520MhP<StoryVideoContent> input = c579520MhP;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                if (!shareContext.LIZJ.getExtras().getBoolean("key_enable_fake_image_with_message", false)) {
                    Observable<C579520MhP<StoryVideoContent>> observableJust = Observable.just(input);
                    Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                    return observableJust;
                }
                final List<IMContact> list = shareContext.LJ;
                final SharePackage sharePackage = shareContext.LIZJ;
                final List<IImShareCallback> list2 = shareContext.LJFF;
                Iterator<T> it = input.LIZLLL.iterator();
                while (it.hasNext()) {
                    if (!((BaseContent) it.next()).isValid()) {
                        Observable<C579520MhP<StoryVideoContent>> observableError = Observable.error(new RuntimeException("append not valid"));
                        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                        return observableError;
                    }
                }
                for (final IMContact iMContact : list) {
                    C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                    String strLIZLLL = C1748520vUd.LIZLLL(iMContact);
                    MessageTask messageTask = c1743650vMmLIZIZ.LIZ;
                    messageTask.LIZIZ = strLIZLLL;
                    messageTask.LJFF = input.LIZIZ;
                    messageTask.LJII = input.LIZJ;
                    messageTask.LIZJ = input.LIZLLL;
                    c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0Mib
                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZJ(Conversation conversation, List list3) {
                        }

                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final /* synthetic */ void LJ(Conversation conversation, List list3, Map map) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZ(Conversation conversation, Message message) {
                            Intrinsics.checkNotNullParameter(conversation, "conversation");
                            List<IImShareCallback> list3 = list2;
                            SharePackage sharePackage2 = sharePackage;
                            List<IMContact> list4 = list;
                            Iterator<T> it2 = list3.iterator();
                            while (it2.hasNext()) {
                                ((IImShareCallback) it2.next()).onShareSuccessWithUser(sharePackage2, list4);
                            }
                            List<IImShareCallback> list5 = list2;
                            SharePackage sharePackage3 = sharePackage;
                            IMContact iMContact2 = iMContact;
                            Iterator<T> it3 = list5.iterator();
                            while (it3.hasNext()) {
                                ((IImShareCallback) it3.next()).onShareSuccessWithSingleUser(sharePackage3, iMContact2);
                            }
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                            List<IImShareCallback> list3 = list2;
                            SharePackage sharePackage2 = sharePackage;
                            List<IMContact> list4 = list;
                            Iterator<T> it2 = list3.iterator();
                            while (it2.hasNext()) {
                                ((IImShareCallback) it2.next()).onShareFailedWithUser(sharePackage2, list4, iMError);
                            }
                        }
                    });
                }
                Observable<C579520MhP<StoryVideoContent>> observableJust2 = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
                return observableJust2;
            }
        };
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(backend, "backend");
        return new PipeLineBackendPipeLine3(first, backend, monitorPipeLine);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        if (t2 instanceof StoryVideoContent) {
            StoryVideoContent storyVideoContent = (StoryVideoContent) t2;
            if (!TextUtils.isEmpty(storyVideoContent.getLocalCheckPic()) && !TextUtils.isEmpty(storyVideoContent.getLocalPoster()) && !TextUtils.isEmpty(storyVideoContent.getLocalVideo()) && storyVideoContent.getPoster() == null) {
                return true;
            }
            return false;
        }
        return false;
    }
}
