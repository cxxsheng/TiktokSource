package com.ss.android.ugc.aweme.im.sdk.detail.item.information;

import X.C0G0D;
import X.C1723450uqC;
import X.C1728540uyP;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1838840xqJ;
import X.C539670KzK;
import X.InterfaceC1749770vWe;
import X.InterfaceC1833140xh7;
import X.InterfaceC1850430y90;
import X.InterfaceC2201231Ayk;
import X.InterfaceC2201251Aym;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupAvatarEditRouter extends BaseActionbarRoute implements WeakHandler.IHandler, InterfaceC2201251Aym {
    public InterfaceC1833140xh7 avatarHelper;
    public String conversationId;
    public Activity currentActivity;

    @Override // X.InterfaceC2201251Aym
    public void onUploadAvatar() {
    }

    public GroupAvatarEditRouter() {
        Activity activityLIZ = C1728540uyP.LIZ();
        this.currentActivity = activityLIZ == null ? ActivityStack.getTopActivity() : activityLIZ;
        C539670KzK c539670KzKLJFF = null;
        try {
            InterfaceC1850430y90 profile = PlatformAbility.LIZIZ.getProfile();
            Activity activity = this.currentActivity;
            WeakHandler weakHandler = new WeakHandler(this);
            QmiHandler.setName2(weakHandler, "GroupAvatarEditRouter_<init>");
            c539670KzKLJFF = profile.LJFF(activity, null, weakHandler, this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.de.it.inf63.gro26", "<i", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LJI(e);
        }
        this.avatarHelper = c539670KzKLJFF;
    }

    @Override // X.InterfaceC2201251Aym
    public void onChooseAvatar(String str) {
        InterfaceC1833140xh7 interfaceC1833140xh7 = this.avatarHelper;
        if (interfaceC1833140xh7 != null) {
            interfaceC1833140xh7.LJJIII(str);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        String str;
        if (message == null) {
            return;
        }
        Object obj = message.obj;
        if (obj instanceof AvatarUri) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
            AvatarUri avatarUri = (AvatarUri) obj;
            if (!C0G0D.LIZIZ(avatarUri.getUrlList()).isEmpty()) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
                C1835430xko c1835430xko = C1838770xqC.LIZ;
                List<String> urlList = avatarUri.getUrlList();
                if (urlList != null) {
                    str = urlList.get(0);
                } else {
                    str = null;
                }
                IRequestListener2<Conversation> iRequestListener2 = new IRequestListener2<Conversation>() { // from class: X.0xi8
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final /* bridge */ /* synthetic */ void onSuccess(Object obj2) {
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFailure: ");
                        sb.append(iMError);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener2
                    public final void onSuccessWithInfo(Conversation conversation, IMError iMError) {
                        String conversationId;
                        Conversation conversation2 = conversation;
                        IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "updateGroupAvatarUrl onSuccess", null);
                        String value = RefreshFrom.CHANGE_AVATAR.getValue();
                        if (conversation2 != null) {
                            conversationId = conversation2.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        EventBusWrapper.post(new C1830460xcn(value, conversationId, null));
                        C1833180xhB.LIZIZ(C1740710vI2.LIZJ(), iMError);
                        C1833180xhB.LIZ(conversation2, "change_group_profile_pic_success");
                    }
                };
                c1835430xko.getClass();
                C1835430xko.LIZJ(conversationLJII, str, null, iRequestListener2);
                return;
            }
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.conversationId = getParam("conversation_id");
        FragmentManager supportFragmentManager = null;
        if (ConversationExtKt.LLILZ(C1723450uqC.LIZ().LJII(this.conversationId))) {
            InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
            Activity activity = this.currentActivity;
            if (activity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activity;
            } else {
                fragmentActivity = null;
            }
            if (fragmentActivity != null) {
                supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            }
            interfaceC1749770vWeLJFF.LIZ(supportFragmentManager, this.conversationId);
        } else {
            try {
                PlatformAbility.LIZIZ.getProfile().LJJIJIIJI(this.currentActivity, null, null, new InterfaceC2201231Ayk() { // from class: X.0xiF
                    @Override // X.InterfaceC2201231Ayk
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC2201231Ayk
                    public final void onAvatarUploadFailed(Exception exc) {
                        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAvatarUploadFailed e: ");
                        sb.append(exc);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC2201231Ayk
                    public final void onChooseAvatarSuccess(String str) {
                        IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "onChooseAvatarSuccess");
                        InterfaceC1833140xh7 interfaceC1833140xh7 = this.LIZ.avatarHelper;
                        if (interfaceC1833140xh7 != null) {
                            interfaceC1833140xh7.LJJIII(str);
                        }
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.de.it.inf63.gro26", "doact", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LJI(e);
            }
        }
        return Boolean.TRUE;
    }
}
