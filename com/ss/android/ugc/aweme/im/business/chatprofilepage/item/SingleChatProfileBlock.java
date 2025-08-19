package com.ss.android.ugc.aweme.im.business.chatprofilepage.item;

import X.AbstractC1755130vfI;
import X.C0FF8;
import X.C0FQ7;
import X.C0FSV;
import X.C0FXC;
import X.C1709030uSw;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1748700vUv;
import X.C1854550yFe;
import X.C555440Ljf;
import Y.ACListenerS16S0200000_2;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.setting.ImFetchUserCheckUidFixSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes54.dex */
public class SingleChatProfileBlock extends AbstractC1755130vfI<SingleChatProfileBlock> implements C0FSV {
    public final MutableSharedFlow<IMUser> v;

    @Override // X.AbstractC1755130vfI
    public int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d351b;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0FSV
    public final MutableSharedFlow LJIIIIZZ() {
        return this.v;
    }

    @Override // X.InterfaceC390600FDb
    public final Pair<Class<?>, Object> LJIIIZ() {
        return new Pair<>(C0FSV.class, this);
    }

    public SingleChatProfileBlock() {
        super(new C0FQ7(null, null, 0, 63));
        this.v = SharedFlowKt.MutableSharedFlow(1, 1, BufferOverflow.DROP_OLDEST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        MutableSharedFlow<IMUser> mutableSharedFlow = this.v;
        Object obj = LJIILLIIL().LIZ.get("init_chat_profile");
        if (obj == null || !(obj instanceof IMUser)) {
            obj = null;
        }
        Intrinsics.checkNotNull(obj);
        mutableSharedFlow.tryEmit(obj);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SingleChatProfileBlock$bindItemView$1(this, null), 3, null);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onResume() {
        super.onResume();
        Object obj = LJIILLIIL().LIZ.get("init_chat_profile");
        Object obj2 = null;
        if (obj != null) {
            if (!(obj instanceof IMUser)) {
                obj = null;
            }
            obj2 = obj;
        }
        Intrinsics.checkNotNull(obj2);
        IMUser iMUser = (IMUser) obj2;
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.NET);
        c0ff8.LIZ.LJ = "SingleChatProfileBlock-onResume";
        c0ff8.LIZ.LIZ = iMUser.getUid();
        c0ff8.LIZ.LIZIZ = iMUser.getSecUid();
        boolean z = !ImFetchUserCheckUidFixSettings.LIZ();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJII = z;
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS892S0100000_8(this, 186));
    }

    public void LJJIJL(IMUser imUser) {
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        if (!Intrinsics.areEqual(LJIILLIIL().LIZ("is_author_supporter"), Boolean.TRUE) || C1709030uSw.LIZJ()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
            SecUidOfIMUserManager.LJFF(imUser.getUid());
            if (ImAbNewReportV3Experiment.LIZ()) {
                C1748700vUv.LJI(C1748700vUv.LIZ, imUser.getUid(), conversationLJII, imUser.getSecUid(), ConversationExtKt.LLFF(conversationLJII), null, "chat_setting", "chat_setting", null, null, 400);
            } else {
                C1748700vUv.LJI(C1748700vUv.LIZ, imUser.getUid(), conversationLJII, imUser.getSecUid(), ConversationExtKt.LLFF(conversationLJII), null, "chat_detail", "chat_detail", null, null, 400);
            }
            if (ImAbNewReportV2Experiment.LIZ()) {
                new C1854550yFe().LJIIZILJ(imUser.getUid(), "chat_setting", "click_user_information_cell", this.f3733t, "", "");
            } else {
                new C1854550yFe().LJIILJJIL(imUser.getUid(), "chat_detail", "click_head", this.f3733t);
            }
        }
    }

    public void LJJIJLIJ(IMUser imUser) {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.avatar);
        UrlModel avatarLarger = imUser.getAvatarLarger();
        List<String> urlList2 = null;
        if (avatarLarger != null) {
            urlList2 = avatarLarger.getUrlList();
        }
        if (urlList2 != null && !urlList2.isEmpty()) {
            ImFrescoHelper.LIZ(simpleDraweeView, imUser.getAvatarLarger(), "SingleChatProfileBlock");
        } else if (C0FXC.LIZ(imUser.getAvatarSmall())) {
            ImFrescoHelper.LIZ(simpleDraweeView, imUser.getAvatarSmall(), "SingleChatProfileBlock1");
        } else {
            UrlModel avatarThumb = imUser.getAvatarThumb();
            if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null && !urlList.isEmpty()) {
                ImFrescoHelper.LIZ(simpleDraweeView, imUser.getAvatarThumb(), "SingleChatProfileBlock2");
            } else {
                C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
                c555440Ljf.LIZ("cause_SingleChatProfileBlock4");
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LJ = R.drawable.im_ic_img_signin_defaultavatar;
                ImFrescoHelper.loadFresco(frescoLoadParams);
            }
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.ob2)).setText(C1729700v0H.LJIILIIL(imUser));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS16S0200000_2(this, imUser, 649));
    }
}
