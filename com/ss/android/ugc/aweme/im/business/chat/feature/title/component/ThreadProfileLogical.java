package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.AbstractC1754990vf4;
import X.C08QN;
import X.C1710510uVK;
import X.C1716300uef;
import X.C1720990umE;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754620veT;
import X.C1864320yVP;
import X.C1864340yVR;
import X.C1864350yVS;
import X.C2309708ua;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.ThreadSubscribeStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class ThreadProfileLogical extends BasicRipsLogic<C1720990umE> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final SessionInfo sessionInfo;

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThreadProfileLogical.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        ConversationInfoServiceLogic conversationInfoServiceLogic;
        MutableLiveData<C1710510uVK> mutableLiveData;
        super.onCreate();
        if (checkShouldShow(C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId())) && (conversationInfoServiceLogic = getConversationInfoServiceLogic()) != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2309708ua(new ALambdaS920S0100000_36(this, 132)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadProfileLogical(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    public final boolean checkShouldShow(Conversation conversation) {
        Boolean boolValueOf;
        Integer numValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadProfileUI, isThreadChat = ");
        if (conversation != null) {
            boolValueOf = Boolean.valueOf(conversation.isThreadChat());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append("checkShouldShow conversation?.threadSubscribeStatus = ");
        if (conversation != null) {
            numValueOf = Integer.valueOf(conversation.getThreadSubscribeStatus());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (conversation == null || !conversation.isThreadChat()) {
            return false;
        }
        if (conversation.getThreadSubscribeStatus() != ThreadSubscribeStatus.SUBSCRIBED.getValue() && conversation.getThreadSubscribeStatus() != ThreadSubscribeStatus.UNSUBSCRIBED.getValue()) {
            setState(AFLambdaS392S0000000_34.get$arr$(126));
            return false;
        }
        setState(AFLambdaS392S0000000_34.get$arr$(125));
        return true;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.0yVS, X.0yVT, android.widget.PopupWindow, com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow] */
    public final void handleClick(View myView) {
        boolean z;
        C1864340yVR c1864340yVR;
        Intrinsics.checkNotNullParameter(myView, "myView");
        IMLog2.LJIIJ(IMModuleTag.THREAD_INFO, "ThreadSubscribePopupWindow handleClick", null);
        final Context context = myView.getContext();
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null && conversationLJII.getThreadSubscribeStatus() == ThreadSubscribeStatus.SUBSCRIBED.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1864320yVP c1864320yVP = new C1864320yVP();
            c1864320yVP.LIZ = R.id.ld__res_0x7f0a4d7d;
            c1864320yVP.LIZIZ = R.drawable.__res_0x7f082b38;
            String string = context.getString(R.string.__res_0x7f114bb3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1864320yVP.LIZ(string);
            c1864320yVP.LJ = R.color.TextPrimary;
            c1864320yVP.LJFF = R.id.ld__res_0x7f0a4d7d;
            c1864320yVP.LJI = "close";
            c1864340yVR = new C1864340yVR(c1864320yVP);
        } else {
            C1864320yVP c1864320yVP2 = new C1864320yVP();
            c1864320yVP2.LIZ = R.id.ld__res_0x7f0a4d7d;
            c1864320yVP2.LIZIZ = R.drawable.__res_0x7f082b29;
            c1864320yVP2.LJ = R.color.TextPrimary;
            c1864320yVP2.LJFF = R.id.ld__res_0x7f0a4d7d;
            c1864320yVP2.LJI = "open";
            String string2 = context.getString(R.string.__res_0x7f114bbb);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c1864320yVP2.LIZ(string2);
            c1864340yVR = new C1864340yVR(c1864320yVP2);
        }
        final ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.sessionInfo.getConversationId());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.mf9);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            myView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        Intrinsics.checkNotNull(context);
        final List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1864340yVR);
        final ?? r4 = new C1864350yVS(context, listListOf) { // from class: X.0yVT
            public final List<C1864340yVR> LJIIJJI;

            @Override // com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow
            public final int LJ() {
                return R.layout.__res_0x7f0d1b5e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, listListOf, 1);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(listListOf, "itemList");
                this.LJIIJJI = listListOf;
            }

            @Override // X.C1864350yVS
            public final void LJIIJ(C1864340yVR itemData, int i) throws Throwable {
                ViewGroup viewGroup;
                Drawable drawable;
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ);
                View view = this.LIZLLL;
                if (view instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view;
                } else {
                    viewGroup = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1b5d, viewGroup, false);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setId(itemData.LIZ);
                SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread.ThreadSubscribePopupWindow.initItemView()");
                Object obj = itemData.LJII;
                if (obj != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(itemData.LJI, obj);
                }
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jsl);
                if (imageView != null && itemData.LIZIZ != -1 && (drawable = ContextCompat.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), itemData.LIZIZ)) != null) {
                    DrawableCompat.wrap(drawable);
                    Drawable drawableMutate = drawable.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), R.color.TextPrimary));
                    imageView.setImageDrawable(drawableMutate);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mfm);
                if (textView != null) {
                    textView.setText(itemData.LIZLLL);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), itemData.LJ));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(itemData.LIZLLL);
                sb.append(", ");
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
                C1435805cv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS42S0100000_4(this, 356));
                new C0MXZ().LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                LinearLayout linearLayout = this.LIZJ;
                if (linearLayout != null) {
                    linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i);
                }
            }
        };
        r4.LJIIJ = new C08QN() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileLogical$handleClick$1$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v5, types: [com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileLogical$handleClick$1$1$onItemClick$1] */
            @Override // X.C08QN
            public final void LIZ(View v) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(v, "v");
                final boolean zAreEqual = Intrinsics.areEqual(v.getTag(R.id.ld__res_0x7f0a4d7d), "open");
                IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ThreadSubscribePopupWindow onItemClick, isSubScribe:");
                sb.append(zAreEqual);
                sb.append("threadSubscribeStatus = ");
                Conversation conversation = conversationLJII;
                if (conversation != null) {
                    numValueOf = Integer.valueOf(conversation.getThreadSubscribeStatus());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                final Context contextLIZJ = C1740710vI2.LIZJ();
                if (!NetworkUtils.isNetworkAvailable(contextLIZJ)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ThreadSubscribePopupWindow onItemClick, isSubScribe:");
                    sb2.append(zAreEqual);
                    sb2.append("return !NetworkAvailable");
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, contextLIZJ, contextLIZJ.getString(R.string.network_unavailable), null, null, 0, false, null, false, 252, null);
                    return;
                }
                if (zAreEqual) {
                    Conversation conversation2 = conversationLJII;
                    if (conversation2 != null && conversation2.getThreadSubscribeStatus() == ThreadSubscribeStatus.SUBSCRIBED.getValue()) {
                        LIZJ();
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f114bbc), null, null, 0, false, null, false, 252, null);
                        C1716300uef c1716300uef = C1716300uef.LIZIZ;
                        String conversationId = conversationLJII.getConversationId();
                        String strValueOf = String.valueOf(conversationLJII.getConversationShortId());
                        String strValueOf2 = String.valueOf(conversationLJII.getRootConversationShortId());
                        c1716300uef.getClass();
                        C1716300uef.LIZIZ(conversationId, strValueOf, strValueOf2, "on");
                        return;
                    }
                } else {
                    Conversation conversation3 = conversationLJII;
                    if (conversation3 != null && conversation3.getThreadSubscribeStatus() == ThreadSubscribeStatus.UNSUBSCRIBED.getValue()) {
                        LIZJ();
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f114bb4), null, null, 0, false, null, false, 252, null);
                        C1716300uef c1716300uef2 = C1716300uef.LIZIZ;
                        String conversationId2 = conversationLJII.getConversationId();
                        String strValueOf3 = String.valueOf(conversationLJII.getConversationShortId());
                        String strValueOf4 = String.valueOf(conversationLJII.getRootConversationShortId());
                        c1716300uef2.getClass();
                        C1716300uef.LIZIZ(conversationId2, strValueOf3, strValueOf4, "off");
                        return;
                    }
                }
                AbstractC1754990vf4 abstractC1754990vf4 = conversationModelImplLIZ;
                final Conversation conversation4 = conversationLJII;
                abstractC1754990vf4.LJIIZILJ(zAreEqual, new IRequestListener<Conversation>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileLogical$handleClick$1$1$onItemClick$1
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        Integer numValueOf2;
                        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS533S0200000_8(contextLIZJ, iMError, 31));
                        IMModuleTag iMModuleTag2 = IMModuleTag.THREAD_INFO;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("updateThreadSubscribeStatus, failedtoStatus = ");
                        sb3.append(zAreEqual);
                        sb3.append(", currentStatus = ");
                        Conversation conversation5 = conversation4;
                        if (conversation5 != null) {
                            numValueOf2 = Integer.valueOf(conversation5.getThreadSubscribeStatus());
                        } else {
                            numValueOf2 = null;
                        }
                        sb3.append(numValueOf2);
                        sb3.append(", error=");
                        sb3.append(iMError);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation5) {
                        Integer numValueOf2;
                        String conversationId3;
                        String string3;
                        String str;
                        Conversation conversation6 = conversation5;
                        IMModuleTag iMModuleTag2 = IMModuleTag.THREAD_INFO;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("updateThreadSubscribeStatus, succeedcurrentStatus = ");
                        Conversation conversation7 = conversation4;
                        String string4 = null;
                        if (conversation7 != null) {
                            numValueOf2 = Integer.valueOf(conversation7.getThreadSubscribeStatus());
                        } else {
                            numValueOf2 = null;
                        }
                        sb3.append(numValueOf2);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                        MapModeKtxKt.runOnUiThread(this, 500L, new ALambdaS561S0200000_36(conversation4, contextLIZJ, 83));
                        C1716300uef c1716300uef3 = C1716300uef.LIZIZ;
                        if (conversation6 != null) {
                            conversationId3 = conversation6.getConversationId();
                            string3 = Long.valueOf(conversation6.getConversationShortId()).toString();
                            string4 = Long.valueOf(conversation6.getRootConversationShortId()).toString();
                        } else {
                            conversationId3 = null;
                            string3 = null;
                        }
                        Conversation conversation8 = conversation4;
                        if (conversation8 != null && conversation8.getThreadSubscribeStatus() == ThreadSubscribeStatus.SUBSCRIBED.getValue()) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        c1716300uef3.getClass();
                        C1716300uef.LIZIZ(conversationId3, string3, string4, str);
                    }
                });
                LIZJ();
            }
        };
        int i = -((int) UIUtils.dip2Px(myView.getContext(), 8.0f));
        r4.LJIIIIZZ();
        if (!r4.LJFF && !r4.isShowing()) {
            if (myView.getWindowToken() != null) {
                IBinder windowToken = myView.getWindowToken();
                Intrinsics.checkNotNullExpressionValue(windowToken, "getWindowToken(...)");
                r4.LIZ(windowToken);
            }
            int[] iArrLIZIZ = r4.LIZIZ(r4.LIZIZ, i, myView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(r4, myView, 0, iArrLIZIZ[0], iArrLIZIZ[1]);
            r4.LJIIIZ();
        }
    }
}
