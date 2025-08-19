package com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar;

import X.AbstractC1718440ui7;
import X.C0MXZ;
import X.C0XNL;
import X.C1435805cv;
import X.C1707880uR5;
import X.C1718220uhl;
import X.C1718240uhn;
import X.C1718260uhp;
import X.C1718450ui8;
import X.C1718460ui9;
import X.C1718500uiD;
import X.C1719250ujQ;
import X.C1722430uoY;
import X.C1723450uqC;
import X.C555440Ljf;
import X.InterfaceC1718370ui0;
import Y.ACListenerS71S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class InputChannelItemView extends FrameLayout {
    public View a;
    public RemoteImageView b;
    public View c;
    public View d;
    public InterfaceC1718370ui0 e;
    public AbstractC1718440ui7 f;
    public int g;
    public boolean h;
    public int i;
    public Drawable j;

    public void LJ(AbstractC1718440ui7 abstractC1718440ui7) {
    }

    public final AbstractC1718440ui7 getChannel() {
        return this.f;
    }

    public final RemoteImageView getIcon() {
        return this.b;
    }

    public final RemoteImageView getMIcon() {
        return this.b;
    }

    public final Drawable getMIconBg() {
        return this.j;
    }

    public final View getMItemView() {
        return this.a;
    }

    public final void LJII() {
        AbstractC1718440ui7 abstractC1718440ui7 = this.f;
        if (abstractC1718440ui7 != null && abstractC1718440ui7.isEnable()) {
            if (this.h) {
                this.h = false;
                setVisibility(this.i);
                return;
            }
            return;
        }
        IMLog2.LIZJ(IMModuleTag.ActionBar, "mChannel is disable");
    }

    public final void LJIIIIZZ() {
        if (this.h) {
            setVisibility(8);
        } else {
            if (getVisibility() == 8) {
                return;
            }
            setVisibility(8);
        }
    }

    public final void LJIIIZ() {
        if (this.h) {
            setVisibility(0);
        } else {
            if (getVisibility() == 0) {
                return;
            }
            setVisibility(0);
        }
    }

    public final void LIZIZ() {
        ViewGroup.LayoutParams layoutParams;
        RemoteImageView remoteImageView = this.b;
        if (remoteImageView != null && (layoutParams = remoteImageView.getLayoutParams()) != null) {
            layoutParams.height = remoteImageView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070671);
            layoutParams.width = remoteImageView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070673);
        }
    }

    public void LJFF() {
        AbstractC1718440ui7 abstractC1718440ui7 = this.f;
        if (abstractC1718440ui7 != null) {
            if (abstractC1718440ui7.LJIIL()) {
                UrlModel urlModelLJIIJJI = abstractC1718440ui7.LJIIJJI();
                if (urlModelLJIIJJI != null) {
                    RemoteImageView remoteImageView = this.b;
                    if (remoteImageView != null) {
                        C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                        c555440Ljf.LIZ.setUrlModel(urlModelLJIIJJI);
                        c555440Ljf.LIZ("cause_BaseInputBarChannel");
                        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                        return;
                    }
                    return;
                }
                if (ImInputDrawerExp.LIZIZ(null)) {
                    if (abstractC1718440ui7.LIZLLL != null) {
                        RemoteImageView remoteImageView2 = this.b;
                        if (remoteImageView2 != null) {
                            remoteImageView2.setImageDrawable(abstractC1718440ui7.LIZLLL);
                        }
                        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BaseInputBarChannel:channelType=");
                        sb.append(abstractC1718440ui7.LIZLLL());
                        sb.append(":preloadToMemoryCache  vectorDrawableCompat!=null");
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        return;
                    }
                    RemoteImageView remoteImageView3 = this.b;
                    if (remoteImageView3 != null) {
                        remoteImageView3.setImageDrawable(LIZJ(abstractC1718440ui7));
                    }
                    IMModuleTag iMModuleTag2 = IMModuleTag.PRELOAD;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BaseInputBarChannel:channelType=");
                    sb2.append(abstractC1718440ui7.LIZLLL());
                    sb2.append(":preloadToMemoryCache normal load");
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    return;
                }
                RemoteImageView remoteImageView4 = this.b;
                if (remoteImageView4 == null) {
                    return;
                }
                remoteImageView4.setImageDrawable(LIZJ(abstractC1718440ui7));
                return;
            }
            if (ImInputDrawerExp.LIZIZ(null)) {
                if (abstractC1718440ui7.LIZLLL != null) {
                    RemoteImageView remoteImageView5 = this.b;
                    if (remoteImageView5 != null) {
                        remoteImageView5.setImageDrawable(abstractC1718440ui7.LIZLLL);
                    }
                    IMModuleTag iMModuleTag3 = IMModuleTag.PRELOAD;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("BaseInputBarChannel:");
                    sb3.append(abstractC1718440ui7.LIZLLL());
                    sb3.append(":preloadToMemoryCache  vectorDrawableCompat!=null");
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    return;
                }
                RemoteImageView remoteImageView6 = this.b;
                if (remoteImageView6 != null) {
                    remoteImageView6.setImageDrawable(LIZJ(abstractC1718440ui7));
                }
                IMModuleTag iMModuleTag4 = IMModuleTag.PRELOAD;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("BaseInputBarChannel:");
                sb4.append(abstractC1718440ui7.LIZLLL());
                sb4.append(":preloadToMemoryCache normal load");
                IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                return;
            }
            RemoteImageView remoteImageView7 = this.b;
            if (remoteImageView7 == null) {
                return;
            }
            remoteImageView7.setImageDrawable(LIZJ(abstractC1718440ui7));
        }
    }

    public final void setChannelClickListener(InterfaceC1718370ui0 interfaceC1718370ui0) {
        this.e = interfaceC1718370ui0;
    }

    public final void setMIcon(RemoteImageView remoteImageView) {
        this.b = remoteImageView;
    }

    public final void setMIconBg(Drawable drawable) {
        this.j = drawable;
    }

    public final void setMItemView(View view) {
        this.a = view;
    }

    public final void LJI(AbstractC1718440ui7 abstractC1718440ui7) {
        abstractC1718440ui7.LJIILJJIL();
        View view = this.c;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
    }

    public Drawable LIZJ(AbstractC1718440ui7 channel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Drawable drawable = getContext().getResources().getDrawable(channel.LJIIJ());
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        return drawable;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (this.h) {
            this.i = i;
            IMLog2.LIZJ(IMModuleTag.ActionBar, "View should not change visible");
        } else {
            super.setVisibility(i);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.old3.bar6.InputChannelItemView", "com_ss_android_ugc_aweme_im_business_chat_feature_input_old_bar_InputChannelItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setVisibilityAndBlock(int i) {
        AbstractC1718440ui7 abstractC1718440ui7 = this.f;
        if (abstractC1718440ui7 != null && abstractC1718440ui7.isEnable()) {
            if (!this.h) {
                this.i = getVisibility();
                setVisibility(i);
                this.h = true;
                return;
            }
            return;
        }
        IMLog2.LIZJ(IMModuleTag.ActionBar, "mChannel is disable");
    }

    public void LIZLLL(String conversationId) {
        String str;
        int i;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:client_chat_type");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ChatRoomEnterType.TypeFormatSingle.getValue())) {
            i = 7;
        } else {
            i = 8;
        }
        if (ImInputDrawerExp.LIZ(Integer.valueOf(i))) {
            NitaPreloader nitaPreloader = NitaPreloader.LIZIZ;
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            nitaPreloader.getClass();
            view = (View) NitaPreloader.LJIIIZ((Activity) context, R.layout.__res_0x7f0d1920, this, "chat_room_input_drawer_input_icon", conversationId).getFirst();
        } else {
            NitaPreloader nitaPreloader2 = NitaPreloader.LIZIZ;
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            nitaPreloader2.getClass();
            view = (View) NitaPreloader.LJIIIZ((Activity) context2, R.layout.__res_0x7f0d1920, this, "chat_room_input", conversationId).getFirst();
        }
        ViewExtensionKt.LIZLLL(view, 17);
        addView(view);
        this.a = this;
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.db4);
        View view2 = this.a;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n_z_res_0x7f0a5fbf);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.a;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.n_0_res_0x7f0a5fc0);
        }
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view4 = this.a;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS71S0100000_34(this, 18));
        }
        new C0MXZ().LJIIJ(this.a);
        this.i = getVisibility();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputChannelItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(AbstractC1718440ui7 channel, int i) {
        Drawable background;
        CharSequence contentDescription;
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.f = channel;
        this.g = i;
        if (channel instanceof C1722430uoY) {
            RemoteImageView remoteImageView = this.b;
            if (remoteImageView != null) {
                remoteImageView.setContentDescription(getContext().getResources().getString(R.string.__res_0x7f1142fe));
            }
        } else {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getCamera().LJIILIIL(channel)) {
                RemoteImageView remoteImageView2 = this.b;
                if (remoteImageView2 != null) {
                    remoteImageView2.setContentDescription(getContext().getResources().getString(R.string.__res_0x7f1142fa));
                }
                platformAbility.getCamera().LJIIIIZZ();
            } else if (channel instanceof C1718460ui9) {
                if (channel.LIZIZ) {
                    RemoteImageView remoteImageView3 = this.b;
                    if (remoteImageView3 != null) {
                        remoteImageView3.setContentDescription(getContext().getResources().getString(R.string.__res_0x7f113ab6));
                    }
                } else {
                    RemoteImageView remoteImageView4 = this.b;
                    if (remoteImageView4 != null) {
                        remoteImageView4.setContentDescription(getContext().getResources().getString(R.string.__res_0x7f113a9b));
                    }
                }
                LIZIZ();
            } else if (channel instanceof C1719250ujQ) {
                if (channel.LIZIZ) {
                    RemoteImageView remoteImageView5 = this.b;
                    if (remoteImageView5 != null) {
                        remoteImageView5.setContentDescription(getContext().getResources().getString(R.string.__res_0x7f113ab6));
                    }
                } else {
                    RemoteImageView remoteImageView6 = this.b;
                    if (remoteImageView6 != null) {
                        remoteImageView6.setContentDescription(getContext().getResources().getString(R.string.__res_0x7f113a8e));
                    }
                }
                LIZIZ();
            } else if (channel instanceof C1718220uhl) {
                RemoteImageView remoteImageView7 = this.b;
                if (remoteImageView7 != null) {
                    remoteImageView7.setContentDescription(getContext().getResources().getString(R.string.__res_0x7f114419));
                }
            } else if (channel instanceof C1718240uhn) {
                if (!channel.LIZIZ) {
                    RemoteImageView remoteImageView8 = this.b;
                    if (remoteImageView8 != null) {
                        remoteImageView8.setContentDescription(getContext().getResources().getString(R.string.__res_0x7f1144ae));
                    }
                    LIZIZ();
                } else {
                    RemoteImageView remoteImageView9 = this.b;
                    if (remoteImageView9 != null) {
                        remoteImageView9.setContentDescription(getContext().getResources().getString(R.string.__res_0x7f113d27));
                    }
                    LIZIZ();
                }
            } else if (channel instanceof C1718260uhp) {
                LIZIZ();
            } else if (channel instanceof C1718450ui8) {
                RemoteImageView remoteImageView10 = this.b;
                if (remoteImageView10 != null) {
                    remoteImageView10.setContentDescription(getContext().getString(R.string.__res_0x7f113aac));
                }
            } else {
                RemoteImageView remoteImageView11 = this.b;
                if (remoteImageView11 != null) {
                    channel.getClass();
                    remoteImageView11.setContentDescription("");
                }
            }
        }
        if (channel.LJIIJ() == 0) {
            View view = this.c;
            if (view != null) {
                C1707880uR5.LIZLLL(view);
            }
            RemoteImageView remoteImageView12 = this.b;
            if (remoteImageView12 != null) {
                C1707880uR5.LIZLLL(remoteImageView12);
                return;
            }
            return;
        }
        RemoteImageView remoteImageView13 = this.b;
        if (remoteImageView13 != null) {
            C1707880uR5.LJFF(remoteImageView13);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1718500uiD c1718500uiDLJIIIZ = channel.LJIIIZ(context);
        String string = null;
        if (c1718500uiDLJIIIZ != null) {
            RemoteImageView remoteImageView14 = this.b;
            if (remoteImageView14 != null && (layoutParams = remoteImageView14.getLayoutParams()) != null) {
                layoutParams.width = c1718500uiDLJIIIZ.LIZ;
                layoutParams.height = c1718500uiDLJIIIZ.LIZIZ;
            } else {
                layoutParams = new FrameLayout.LayoutParams(c1718500uiDLJIIIZ.LIZ, c1718500uiDLJIIIZ.LIZIZ);
            }
            RemoteImageView remoteImageView15 = this.b;
            if (remoteImageView15 != null) {
                int i2 = c1718500uiDLJIIIZ.LIZJ;
                remoteImageView15.setPadding(i2, i2, i2, i2);
            }
            RemoteImageView remoteImageView16 = this.b;
            if (remoteImageView16 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView16, layoutParams);
            }
        }
        LJFF();
        RemoteImageView remoteImageView17 = this.b;
        if (remoteImageView17 != null) {
            background = remoteImageView17.getBackground();
        } else {
            background = null;
        }
        this.j = background;
        RemoteImageView remoteImageView18 = this.b;
        if (remoteImageView18 != null) {
            if (!channel.LIZ.LJIILJJIL && !channel.LIZJ) {
                z = false;
            } else {
                z = true;
            }
            remoteImageView18.setActivated(z);
        }
        RemoteImageView remoteImageView19 = this.b;
        if (remoteImageView19 != null) {
            remoteImageView19.setSelected(channel.LIZIZ);
        }
        LJI(channel);
        View view2 = this.a;
        RemoteImageView remoteImageView20 = this.b;
        if (remoteImageView20 != null && (contentDescription = remoteImageView20.getContentDescription()) != null) {
            string = contentDescription.toString();
        }
        C1435805cv.LIZJ(view2, string);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputChannelItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
