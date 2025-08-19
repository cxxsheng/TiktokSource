package kotlin.jvm.internal;

import X.C05I3;
import X.C1110930euG;
import X.C1275304s8;
import X.C1275504sA;
import X.C1394405Rb;
import X.C1471105ic;
import X.C1EQ1;
import X.C555440Ljf;
import X.InterfaceC1110690ets;
import X.ViewOnTouchListenerC2353821GyH;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.B2CQuickReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.B2cQuickReplyState;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.utils.SelfFansGroupTitleBarAnimateHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.listen.guide.component.profile_guide.ProfileGuideComponent;
import com.ss.android.ugc.aweme.setting.ui.SettingBottomPushSwitchDialog;
import com.ss.android.ugc.aweme.shortvideo.payment.PriceSettingPanelFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public class ALambdaS225S0300000_2 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S0300000_2(SelfFansGroupTitleBarAnimateHelper selfFansGroupTitleBarAnimateHelper, Fragment fragment, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = selfFansGroupTitleBarAnimateHelper;
        this.l0 = fragment;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S0300000_2(MangoOutShareBackFlowDialog mangoOutShareBackFlowDialog, AvatarImageView avatarImageView, DuxTextView duxTextView, int i) {
        super(1);
        this.$t = i;
        this.l2 = mangoOutShareBackFlowDialog;
        this.l0 = avatarImageView;
        this.l1 = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S0300000_2(ProfileGuideComponent profileGuideComponent, ProfileGuideComponent.GuideEntrance guideEntrance, DuxPopupNotice.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l2 = profileGuideComponent;
        this.l0 = guideEntrance;
        this.l1 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S0300000_2(PriceSettingPanelFragment priceSettingPanelFragment, Context context, FrameLayout frameLayout, int i) {
        super(1);
        this.$t = i;
        this.l2 = priceSettingPanelFragment;
        this.l0 = context;
        this.l1 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS225S0300000_2(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function0<Unit> function0, Ref.ObjectRef<Dialog> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = booleanRef;
        this.l0 = booleanRef2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS225S0300000_2(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef<C05I3> objectRef, B2CQuickReplyCellLogic b2CQuickReplyCellLogic) {
        super(1);
        this.$t = b2CQuickReplyCellLogic;
        this.l1 = booleanRef;
        this.l0 = booleanRef2;
        this.l2 = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        FollowAwemeModel followAwemeModel = (FollowAwemeModel) obj;
        if (followAwemeModel != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) aLambdaS225S0300000_2.l1, new ACListenerS4S0300000_2((AbsMoreMenuDialog) aLambdaS225S0300000_2.l2, followAwemeModel, (Function1) aLambdaS225S0300000_2.l0, 38));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.BooleanRef) aLambdaS225S0300000_2.l2).element = true;
        ((Function0) aLambdaS225S0300000_2.l0).invoke();
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aLambdaS225S0300000_2.l1).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.BooleanRef) aLambdaS225S0300000_2.l2).element = true;
        ((Function0) aLambdaS225S0300000_2.l0).invoke();
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aLambdaS225S0300000_2.l1).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        UrlModel avatarThumb;
        IMUser iMUser = (IMUser) obj;
        ((MangoOutShareBackFlowDialog) aLambdaS225S0300000_2.l2).shareUser = iMUser;
        C555440Ljf c555440Ljf = new C555440Ljf((AvatarImageView) aLambdaS225S0300000_2.l0);
        c555440Ljf.LIZ("cause_MangoOutShareBackFlowDialog");
        String nickName = null;
        if (iMUser != null) {
            avatarThumb = iMUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        c555440Ljf.LIZ.setUrlModel(avatarThumb);
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        DuxTextView duxTextView = (DuxTextView) aLambdaS225S0300000_2.l1;
        if (duxTextView != null) {
            if (iMUser != null) {
                nickName = iMUser.getNickName();
            }
            duxTextView.setText(nickName);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f08302a);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextReverse));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS4S0300000_2((DuxPopupNotice.Builder) aLambdaS225S0300000_2.l1, (ProfileGuideComponent) aLambdaS225S0300000_2.l2, (ProfileGuideComponent.GuideEntrance) aLambdaS225S0300000_2.l0, 106));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText("添加");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS4S0300000_2((ProfileGuideComponent) aLambdaS225S0300000_2.l2, (ProfileGuideComponent.GuideEntrance) aLambdaS225S0300000_2.l0, (DuxPopupNotice.Builder) aLambdaS225S0300000_2.l1, 107));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        Boolean bool = (Boolean) obj;
        View view = (View) aLambdaS225S0300000_2.l2;
        if (view != null) {
            SettingBottomPushSwitchDialog settingBottomPushSwitchDialog = (SettingBottomPushSwitchDialog) aLambdaS225S0300000_2.l0;
            Intrinsics.checkNotNull(bool);
            settingBottomPushSwitchDialog.setChecked(view, bool.booleanValue());
        }
        View view2 = (View) aLambdaS225S0300000_2.l1;
        if (view2 != null) {
            SettingBottomPushSwitchDialog settingBottomPushSwitchDialog2 = (SettingBottomPushSwitchDialog) aLambdaS225S0300000_2.l0;
            Intrinsics.checkNotNull(bool);
            settingBottomPushSwitchDialog2.setSwitchedEnable(view2, bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        String strLJII;
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        C1110930euG c1110930euG = (C1110930euG) aLambdaS225S0300000_2.l1;
        if (c1110930euG == null || (strLJII = c1110930euG.LJII()) == null) {
            strLJII = "添加";
        }
        duxButton.setText(strLJII);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2((InterfaceC1110690ets) aLambdaS225S0300000_2.l2, (Ref.ObjectRef) aLambdaS225S0300000_2.l0, 170));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((Function0) aLambdaS225S0300000_2.l2).invoke();
        } else {
            ((DialogInterface) aLambdaS225S0300000_2.l1).dismiss();
            DuxToast.showText((Activity) aLambdaS225S0300000_2.l0, R.string.__res_0x7f1108d7);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText("去看看");
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS225S0300000_2.l1, R.color.__res_0x7f06103a));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2((DuxPopupNotice.Builder) aLambdaS225S0300000_2.l2, (Aweme) aLambdaS225S0300000_2.l0, 472));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText(((C1EQ1) aLambdaS225S0300000_2.l2).LIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2((Ref.BooleanRef) aLambdaS225S0300000_2.l0, (Ref.ObjectRef) aLambdaS225S0300000_2.l1, 536));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        B2cQuickReplyState setState = (B2cQuickReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(((Ref.BooleanRef) aLambdaS225S0300000_2.l1).element, (C05I3) ((Ref.ObjectRef) aLambdaS225S0300000_2.l0).element, new ALambdaS918S0100000_34((B2CQuickReplyCellLogic) aLambdaS225S0300000_2.l2, 615));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        ((SelfFansGroupTitleBarAnimateHelper) aLambdaS225S0300000_2.l2).getClass();
        if (!Intrinsics.areEqual(Boolean.FALSE, (Boolean) obj)) {
            ((SelfFansGroupTitleBarAnimateHelper) aLambdaS225S0300000_2.l2).LLJJJIL(((Ref.IntRef) aLambdaS225S0300000_2.l1).element, (Fragment) aLambdaS225S0300000_2.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        IMMember iMMember = (IMMember) obj;
        if (iMMember != null) {
            String displayName = iMMember.getDisplayName();
            if (displayName != null && displayName.length() > 0) {
                DmtTextView dmtTextView = (DmtTextView) aLambdaS225S0300000_2.l1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(iMMember.getDisplayName());
                dmtTextView.setText(StringBuilderCache.release(sb));
            }
            ((RelativeLayout) aLambdaS225S0300000_2.l2).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((RelativeLayout) aLambdaS225S0300000_2.l2, new ACListenerS40S0100000_2((ImageView) aLambdaS225S0300000_2.l0, 2489));
        } else {
            IMLog.LIZJ("the imMember is null");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.04s8, X.04sA] */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS225S0300000_2 aLambdaS225S0300000_2, Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C1471105ic.LIZIZ(Long.valueOf(((Number) it.next()).longValue())));
        }
        arrayList.add(0, "价格建议");
        PriceSettingPanelFragment priceSettingPanelFragment = (PriceSettingPanelFragment) aLambdaS225S0300000_2.l2;
        if (priceSettingPanelFragment.suggestionPriceView == null) {
            ?? r4 = new C1275304s8() { // from class: X.04sA
                @Override // X.C1275304s8
                public final void LLLLIL(C1275404s9 holder, String text, int i) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(text, "text");
                    if (i == 0) {
                        holder.h2(MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(holder.itemView.getContext(), 12.0f)), text, false, false);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(text);
                    sb.append(" 元");
                    holder.h2(MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(holder.itemView.getContext(), 12.0f)), StringBuilderCache.release(sb), LLLLJI(i), true);
                }
            };
            r4.b = new ALambdaS580S0200000_2(arrayList, (ArrayList<String>) aLambdaS225S0300000_2.l2, (PriceSettingPanelFragment) 11);
            priceSettingPanelFragment.suggestionAdapter = r4;
            PriceSettingPanelFragment priceSettingPanelFragment2 = (PriceSettingPanelFragment) aLambdaS225S0300000_2.l2;
            ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH = new ViewOnTouchListenerC2353821GyH((Context) aLambdaS225S0300000_2.l0, null, 0);
            PriceSettingPanelFragment priceSettingPanelFragment3 = (PriceSettingPanelFragment) aLambdaS225S0300000_2.l2;
            viewOnTouchListenerC2353821GyH.setLayoutManager(new LinearLayoutManager(viewOnTouchListenerC2353821GyH.getContext(), 0, false));
            viewOnTouchListenerC2353821GyH.addItemDecoration(new C1394405Rb());
            viewOnTouchListenerC2353821GyH.setAdapter(priceSettingPanelFragment3.suggestionAdapter);
            priceSettingPanelFragment2.suggestionPriceView = viewOnTouchListenerC2353821GyH;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            int iDip2Px = (int) UIUtils.dip2Px((Context) aLambdaS225S0300000_2.l0, 8.0f);
            layoutParams.topMargin = iDip2Px;
            layoutParams.bottomMargin = iDip2Px;
            ((FrameLayout) aLambdaS225S0300000_2.l1).addView(((PriceSettingPanelFragment) aLambdaS225S0300000_2.l2).suggestionPriceView, layoutParams);
        }
        FrameLayout frameLayout = (FrameLayout) aLambdaS225S0300000_2.l1;
        Intrinsics.checkNotNull(frameLayout);
        ViewExtensionsKt.LJIIIIZZ(frameLayout);
        C1275504sA c1275504sA = ((PriceSettingPanelFragment) aLambdaS225S0300000_2.l2).suggestionAdapter;
        if (c1275504sA != null) {
            c1275504sA.a.clear();
            c1275504sA.a.addAll(arrayList);
            c1275504sA.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S0300000_2(DmtTextView dmtTextView, RelativeLayout relativeLayout, ImageView imageView, int i) {
        super(1);
        this.$t = i;
        this.l1 = dmtTextView;
        this.l2 = relativeLayout;
        this.l0 = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S0300000_2(DuxPopupNotice.Builder builder, ProfileGuideComponent profileGuideComponent, ProfileGuideComponent.GuideEntrance guideEntrance, int i) {
        super(1);
        this.$t = i;
        this.l1 = builder;
        this.l2 = profileGuideComponent;
        this.l0 = guideEntrance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S0300000_2(Context context, DuxPopupNotice.Builder builder, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l2 = builder;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS225S0300000_2(C1110930euG c1110930euG, C1110930euG c1110930euG2, InterfaceC1110690ets interfaceC1110690ets, Ref.ObjectRef<DuxPopupNotice> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = c1110930euG;
        this.l2 = c1110930euG2;
        this.l0 = interfaceC1110690ets;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS225S0300000_2(View view, View view2, AbsMoreMenuDialog absMoreMenuDialog, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = view;
        this.l2 = view2;
        this.l0 = absMoreMenuDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS225S0300000_2(Function0 function0, Function0<Unit> function02, DialogInterface dialogInterface, Activity activity) {
        super(1);
        this.$t = activity;
        this.l2 = function0;
        this.l1 = function02;
        this.l0 = dialogInterface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS225S0300000_2(View view, View view2, SettingBottomPushSwitchDialog settingBottomPushSwitchDialog, int i) {
        super(1);
        this.$t = i;
        this.l2 = view;
        this.l1 = view2;
        this.l0 = settingBottomPushSwitchDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS225S0300000_2(C1EQ1 c1eq1, C1EQ1 c1eq12, Ref.BooleanRef booleanRef, Ref.ObjectRef<DuxPopupNotice> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = c1eq1;
        this.l0 = c1eq12;
        this.l1 = booleanRef;
    }
}
