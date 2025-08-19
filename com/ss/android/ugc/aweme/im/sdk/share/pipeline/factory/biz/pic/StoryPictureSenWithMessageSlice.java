package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic;

import X.AbstractC580110MiM;
import X.C1847130y3g;
import X.C579520MhP;
import X.C580350Mik;
import X.InterfaceC2397151Ily;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic.ABIMSharePicNewInstanceFix;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryPictureSenWithMessageSlice extends AbstractC580110MiM<StoryPictureContent> {
    public static volatile StoryPictureSenWithMessageSlice LIZ;

    public static StoryPictureSenWithMessageSlice LJII() {
        if (LIZ == null) {
            synchronized (StoryPictureSenWithMessageSlice.class) {
                if (LIZ == null) {
                    LIZ = new StoryPictureSenWithMessageSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.AbstractC580110MiM
    public final InterfaceC2397151Ily<C579520MhP<StoryPictureContent>, C579520MhP<StoryPictureContent>> LJI() {
        return new MonitorPipeLine<C579520MhP<StoryPictureContent>, C579520MhP<StoryPictureContent>>() { // from class: X.0vMo
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final String LIZIZ() {
                return "image_upload_opt_with_message";
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<StoryPictureContent>> LIZLLL(C579520MhP<StoryPictureContent> c579520MhP, C1847130y3g shareContext) {
                StoryPictureContent storyPictureContent;
                String str;
                C579520MhP<StoryPictureContent> input = c579520MhP;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                List<String> listLJ = C1748520vUd.LJ(shareContext.LJ);
                C1724620us5 c1724620us5 = shareContext.LIZ;
                Iterator it = ((ArrayList) listLJ).iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (((Boolean) ABIMSharePicNewInstanceFix.LIZ.getValue()).booleanValue()) {
                        BaseContent baseContentCopyWithoutRef = input.LIZ.copyWithoutRef();
                        if (baseContentCopyWithoutRef instanceof StoryPictureContent) {
                            storyPictureContent = (StoryPictureContent) baseContentCopyWithoutRef;
                        } else {
                            storyPictureContent = null;
                        }
                    } else {
                        storyPictureContent = (StoryPictureContent) input.LIZ;
                    }
                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                    Map<String, String> map = c1724620us5.LJIJI;
                    String str3 = "";
                    if (map == null || (str = map.get("message_click_btn")) == null) {
                        str = "";
                    }
                    HashMap<String, String> map2 = new HashMap<>();
                    String str4 = c1724620us5.LIZ;
                    if (str4 == null) {
                        str4 = "";
                    }
                    map2.put("message_enter_from", str4);
                    String str5 = c1724620us5.LIZIZ;
                    if (str5 != null) {
                        str3 = str5;
                    }
                    map2.put("message_enter_method", str3);
                    map2.put("message_click_btn", str);
                    iChatRoomServiceLIZIZ.LJJLIIJ(str2, storyPictureContent, c1724620us5, map2, shareContext.LIZJ, new InterfaceC1736910vBu() { // from class: X.0vMq
                        @Override // X.InterfaceC1736910vBu
                        public final void onMsgSend() {
                        }
                    });
                }
                Observable<C579520MhP<StoryPictureContent>> observableJust = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // X.AbstractC580110MiM
    public final InterfaceC2397151Ily<C579520MhP<StoryPictureContent>, C579520MhP<StoryPictureContent>> LJ() {
        return new MonitorPipeLine<C579520MhP<StoryPictureContent>, C579520MhP<StoryPictureContent>>() { // from class: X.0Mie
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<StoryPictureContent>> LIZLLL(C579520MhP<StoryPictureContent> c579520MhP, C1847130y3g shareContext) {
                C579520MhP<StoryPictureContent> input = c579520MhP;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                final List<IMContact> list = shareContext.LJ;
                final SharePackage sharePackage = shareContext.LIZJ;
                final List<IImShareCallback> list2 = shareContext.LJFF;
                Iterator<T> it = input.LIZLLL.iterator();
                while (it.hasNext()) {
                    if (!((BaseContent) it.next()).isValid()) {
                        Observable<C579520MhP<StoryPictureContent>> observableError = Observable.error(new RuntimeException("append not valid"));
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
                    c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0Mif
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
                Observable<C579520MhP<StoryPictureContent>> observableJust = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        if (!(t2 instanceof StoryPictureContent) || !C580350Mik.LIZ(t2) || !shareContext.LIZJ.getExtras().getBoolean("key_enable_fake_image_with_message", false)) {
            return false;
        }
        return true;
    }
}
