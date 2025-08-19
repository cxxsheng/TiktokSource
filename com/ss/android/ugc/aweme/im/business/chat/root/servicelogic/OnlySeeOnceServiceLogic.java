package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1718080uhX;
import X.C1729660v0D;
import X.C1848990y6g;
import X.InterfaceC1718340uhx;
import X.InterfaceC1728110uxi;
import X.InterfaceC568770MCi;
import X.ViewOnTouchListenerC1728920uz1;
import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.ss.android.ugc.aweme.im.abtest.ImLongTouchScrollSwitchSetting;
import com.ss.android.ugc.aweme.im.abtest.ImLongTouchScrollTimeSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OnlySeeOnceServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS14S0600000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class OnlySeeOnceServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final SessionInfo f;
    public final InputPanelParams g;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OnlySeeOnceServiceLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(OnlySeeOnceServiceLogic.class, "albumQuickSendApi", "getAlbumQuickSendApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(OnlySeeOnceServiceLogic.class, "chatPadServiceLogic", "getChatPadServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatPadServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final boolean LJIILLIIL() {
        boolean z;
        List<MediaModel> value;
        Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
        if (!ImTextOnceViewShowExperiment.LIZ(this.f.isGroupChat())) {
            return false;
        }
        String conversationId = this.f.getConversationId();
        IMUser singleChatFromUser = this.f.getSingleChatFromUser();
        boolean zIsGroupChat = this.f.isGroupChat();
        LiveData<List<MediaModel>> liveDataExposeState = ((AlbumQuickSendApi) this.d.getValue(this, h[1])).exposeState();
        if (liveDataExposeState != null && (value = liveDataExposeState.getValue()) != null && !value.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (TextOnceViewHelper.LJ(conversationId, singleChatFromUser, zIsGroupChat, z, this.f)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlySeeOnceServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.d = getInjectionAware().LJIIIZ(this, AlbumQuickSendApi.class, null);
        this.e = getInjectionAware().LJI(this, ChatPadServiceLogic.class, null);
        this.f = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.g = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
    }

    public final void LJIIZILJ(Context context, View view, ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1, final InterfaceC568770MCi itemClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        final C1848990y6g c1848990y6g = new C1848990y6g(context, C1729660v0D.LIZ(context), 1);
        c1848990y6g.LJIIIZ = new InterfaceC568770MCi() { // from class: X.0uhO
            @Override // X.InterfaceC568770MCi
            public final void LIZ(View clickedView) {
                List<MediaModel> value;
                Intrinsics.checkNotNullParameter(clickedView, "clickedView");
                clickedView.getContext();
                String conversationId = this.LIZ.f.getConversationId();
                OnlySeeOnceServiceLogic onlySeeOnceServiceLogic = this.LIZ;
                LiveData<List<MediaModel>> liveDataExposeState = ((AlbumQuickSendApi) onlySeeOnceServiceLogic.d.getValue(onlySeeOnceServiceLogic, OnlySeeOnceServiceLogic.h[1])).exposeState();
                if (liveDataExposeState != null) {
                    value = liveDataExposeState.getValue();
                } else {
                    value = null;
                }
                C1729660v0D.LIZIZ(clickedView, conversationId, C1748690vUu.LIZIZ(value));
                itemClickListener.LIZ(clickedView);
            }
        };
        if (this.g.LIZ.isInPadMode() && (view.getContext() instanceof LifecycleOwner)) {
            final ALambdaS14S0600000_34 aLambdaS14S0600000_34 = new ALambdaS14S0600000_34(c1848990y6g, view, this, context, viewOnTouchListenerC1728920uz1, itemClickListener, 1);
            c1848990y6g.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0uhb
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    OnlySeeOnceServiceLogic onlySeeOnceServiceLogic = this.a;
                    ChatPadServiceLogic chatPadServiceLogic = (ChatPadServiceLogic) onlySeeOnceServiceLogic.e.getValue(onlySeeOnceServiceLogic, OnlySeeOnceServiceLogic.h[2]);
                    if (chatPadServiceLogic != null) {
                        chatPadServiceLogic.LJIJJ(aLambdaS14S0600000_34);
                    }
                }
            });
            ChatPadServiceLogic chatPadServiceLogic = (ChatPadServiceLogic) this.e.getValue(this, h[2]);
            if (chatPadServiceLogic != null) {
                chatPadServiceLogic.LJIJI(aLambdaS14S0600000_34);
            }
        }
        C1848990y6g.LIZLLL(c1848990y6g, view, true, 2);
        if (ImLongTouchScrollSwitchSetting.LIZ() && viewOnTouchListenerC1728920uz1 != null) {
            viewOnTouchListenerC1728920uz1.k = new C1718080uhX(c1848990y6g.LIZJ(), new InterfaceC1718340uhx() { // from class: X.0uhU
                @Override // X.InterfaceC1718340uhx
                public final void LIZJ(View touchedItemView) {
                    Intrinsics.checkNotNullParameter(touchedItemView, "touchedItemView");
                    C1720800ulv.LIZ(touchedItemView, false);
                }

                @Override // X.InterfaceC1718340uhx
                public final void LIZ(View touchedItemView) {
                    Intrinsics.checkNotNullParameter(touchedItemView, "touchedItemView");
                    AhaUtil.Companion.getClass();
                    C559490LqC c559490LqCVibrate = Hardware.LIZ.vibrate();
                    long jLIZ = ImLongTouchScrollTimeSetting.LIZ();
                    c559490LqCVibrate.getClass();
                    C559490LqC.LIZIZ(jLIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1848990y6g);
                }

                @Override // X.InterfaceC1718340uhx
                public final void LIZIZ(View touchedItemView) {
                    Intrinsics.checkNotNullParameter(touchedItemView, "touchedItemView");
                    C1720800ulv.LIZ(touchedItemView, true);
                    AhaUtil.Companion.getClass();
                    C559490LqC c559490LqCVibrate = Hardware.LIZ.vibrate();
                    long jLIZ = ImLongTouchScrollTimeSetting.LIZ();
                    c559490LqCVibrate.getClass();
                    C559490LqC.LIZIZ(jLIZ);
                }
            });
        }
    }
}
