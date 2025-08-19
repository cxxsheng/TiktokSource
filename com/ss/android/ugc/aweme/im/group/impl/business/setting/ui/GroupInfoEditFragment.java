package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.AbstractC1834280xix;
import X.C06SA;
import X.C0FQE;
import X.C0MS0;
import X.C0XKR;
import X.C1435805cv;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1754620veT;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C397250Fb6;
import X.C398280Fcl;
import X.InterfaceC1834850xjs;
import X.InterfaceC1847080y3b;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS558S0100000_36;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMGroupChatConfigSetting;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.ALambdaS20S1110000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class GroupInfoEditFragment extends IMBaseFragment implements ViewTreeObserver.OnGlobalLayoutListener {
    public Map<Integer, View> g;
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10620m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public String q;
    public String r;
    public ConversationModelImpl s;

    /* renamed from: t, reason: collision with root package name */
    public String f10621t;
    public String u;
    public boolean v;
    public int w;
    public final Lazy x;
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "GroupInfoEditFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1814;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/GroupInfoEditFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GroupInfoEditFragment";
    }

    public GroupInfoEditFragment() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, X.InterfaceC1834940xk1
    public final boolean jN() {
        onBackPressed();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final View vV() {
        return AV();
    }

    public final DmtEditText AV() {
        return (DmtEditText) this.j.getValue();
    }

    public final RelativeLayout EV() {
        return (RelativeLayout) this.l.getValue();
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.p.getValue();
    }

    public final ImTextTitleBar getTitleBar() {
        return (ImTextTitleBar) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void wV() {
        EV().setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void xV() {
        EV().setVisibility(8);
    }

    public final int BV() {
        int i = this.w;
        if (i != 2 && i != 3 && i != 4) {
            return IMGroupChatConfigSetting.LIZ().getGroupAnnouncementCountLimit();
        }
        return IMGroupChatConfigSetting.LIZ().getGroupDesCountLimit();
    }

    public final String CV() {
        int i = this.w;
        Conversation conversationLIZIZ = null;
        if (i == 4) {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            ConversationModelImpl conversationModelImpl = this.s;
            if (conversationModelImpl != null) {
                conversationLIZIZ = conversationModelImpl.LIZIZ();
            }
            String strLJJJJI = GroupConfigsManager.LJJJJI(conversationLIZIZ);
            if (TextUtils.isEmpty(strLJJJJI)) {
                String string = getResources().getString(R.string.__res_0x7f11430f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            return strLJJJJI;
        }
        if (i != 2 && i != 3) {
            GroupConfigsManager groupConfigsManager2 = GroupConfigsManager.LIZ;
            ConversationModelImpl conversationModelImpl2 = this.s;
            if (conversationModelImpl2 != null) {
                conversationLIZIZ = conversationModelImpl2.LIZIZ();
            }
            String strLJJJIL = GroupConfigsManager.LJJJIL(conversationLIZIZ);
            if (!TextUtils.isEmpty(strLJJJIL)) {
                return strLJJJIL;
            }
            String string2 = getResources().getString(R.string.__res_0x7f11120c);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        GroupConfigsManager groupConfigsManager3 = GroupConfigsManager.LIZ;
        ConversationModelImpl conversationModelImpl3 = this.s;
        if (conversationModelImpl3 != null) {
            conversationLIZIZ = conversationModelImpl3.LIZIZ();
        }
        String strLJJJJI2 = GroupConfigsManager.LJJJJI(conversationLIZIZ);
        if (!TextUtils.isEmpty(strLJJJJI2)) {
            return strLJJJJI2;
        }
        String string3 = getResources().getString(R.string.__res_0x7f1140da);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public final void IV() {
        int length;
        String strValueOf;
        TextView textView = (TextView) this.k.getValue();
        Editable text = AV().getText();
        if (text != null) {
            length = text.length();
        } else {
            length = 0;
        }
        int iBV = BV() - length;
        if (iBV <= 4) {
            textView.setVisibility(0);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f060156));
            strValueOf = String.valueOf(iBV);
        } else if (iBV <= 9) {
            textView.setVisibility(0);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f060198));
            strValueOf = String.valueOf(iBV);
        } else {
            textView.setVisibility(8);
            strValueOf = "";
        }
        textView.setText(strValueOf);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
        String stringExtra;
        String str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.q = arguments.getString("editInfo");
            this.r = arguments.getString("conversation_id");
            this.f10621t = arguments.getString("source");
            this.u = arguments.getString("enter_from");
            this.w = arguments.getInt("type", 1);
        }
        String str2 = this.u;
        if (str2 == null || str2.length() == 0) {
            Intent intent = requireActivity().getIntent();
            if (intent != null) {
                stringExtra = intent.getStringExtra("enter_from");
            } else {
                stringExtra = null;
            }
            this.u = stringExtra;
        }
        int i = this.w;
        if ((i == 1 || i == 2 || i == 4) && (str = this.r) != null) {
            this.s = C1754620veT.LIZ(str);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() throws Resources.NotFoundException {
        int height;
        boolean z;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Rect rect = new Rect();
        FragmentActivity activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, rect);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            height = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight();
        } else {
            height = 0;
        }
        int iLIZLLL = C0XKR.LIZLLL(getActivity());
        int statusBarHeight = ScreenUtils.getStatusBarHeight();
        if (((height - rect.bottom) - iLIZLLL) + statusBarHeight >= (((height - iLIZLLL) - statusBarHeight) / 10) * 3) {
            z = true;
        } else {
            z = false;
        }
        if (this.v == z) {
            return;
        }
        this.v = z;
        if (!z) {
            EV().setVisibility(8);
        } else {
            EV().setVisibility(0);
        }
    }

    public void updateTitleBar() {
        String string;
        Resources resources;
        float f;
        String string2;
        String str = this.q;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strLIZIZ = C0MS0.LIZIZ(str);
        Editable text = AV().getText();
        if (text != null && (string2 = text.toString()) != null) {
            str2 = string2;
        }
        boolean z = !TextUtils.equals(strLIZIZ, C0MS0.LIZIZ(str2));
        ViewGroup rightView = getTitleBar().getRightView();
        if (rightView != null) {
            rightView.setEnabled(z);
            if (z) {
                f = 1.0f;
            } else {
                f = 0.34f;
            }
            rightView.setAlpha(f);
        }
        ViewGroup rightView2 = getTitleBar().getRightView();
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null || (string = resources.getString(R.string.__res_0x7f111219)) == null) {
            string = "保存";
        }
        C1435805cv.LIZJ(rightView2, string);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public void initView() throws Resources.NotFoundException {
        ViewTreeObserver viewTreeObserver;
        View view = getView();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this);
        }
        String str = this.q;
        if (str != null && str.length() > 0) {
            AV().setText(str);
            AV().setSelection(str.length());
        }
        int i = this.w;
        if (i != 2 && i != 3 && i != 4) {
            getTitleBar().setTitle(R.string.__res_0x7f111206);
        } else {
            getTitleBar().setTitle(R.string.__res_0x7f1140fe);
        }
        DmtStatusView statusView = getStatusView();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        statusView.setBuilder(builderCreateDefaultBuilder);
        updateTitleBar();
        IV();
        JV();
        if (ImSafeGroupBigFontSetting.LIZ()) {
            C398280Fcl.LIZ(getTitleBar());
            IMViewExtKt.LIZLLL(AV(), UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(16), 0);
            AV().setPadding(UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(16));
            IMViewExtKt.setTopMargin((View) this.o.getValue(), UExKt.LIZIZ(8));
            IMViewExtKt.setBottomMargin((View) this.o.getValue(), UExKt.LIZIZ(10));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void onBackPressed() {
        Context contextLIZJ;
        String string;
        String str = this.q;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strLIZIZ = C0MS0.LIZIZ(str);
        Editable text = AV().getText();
        if (text != null && (string = text.toString()) != null) {
            str2 = string;
        }
        if (TextUtils.equals(strLIZIZ, C0MS0.LIZIZ(str2))) {
            C06SA c06sa = this.c;
            if (c06sa != null) {
                c06sa.x(-9999, null);
                return;
            }
            return;
        }
        KeyboardUtils.dismissKeyboard(getView());
        AV().clearFocus();
        if (getContext() != null) {
            contextLIZJ = getContext();
        } else {
            contextLIZJ = C1740710vI2.LIZJ();
        }
        int i = this.w;
        if (i != 2 && i != 3 && i != 4) {
            if (i == 1) {
                if (contextLIZJ != null) {
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextLIZJ);
                    duxAlertDialogBuilder.title(R.string.__res_0x7f111216);
                    DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f111207, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                    duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f111215, new ALambdaS973S0100000_36(this, 16));
                    duxAlertDialogBuilder.show();
                    return;
                }
                C06SA c06sa2 = this.c;
                if (c06sa2 == null) {
                    return;
                }
                c06sa2.x(-9999, null);
                return;
            }
            DmtDialog.Builder builder = new DmtDialog.Builder(contextLIZJ);
            builder.setMessage(R.string.__res_0x7f111216);
            builder.setPositiveButton(R.string.__res_0x7f111207, (DialogInterface.OnClickListener) null);
            builder.setNegativeButton(R.string.__res_0x7f111215, new ACListenerS558S0100000_36(this, 7));
            builder.create().showDmtDialog();
            return;
        }
        DmtDialog.Builder builder2 = new DmtDialog.Builder(contextLIZJ);
        builder2.setMessage(R.string.__res_0x7f114365);
        builder2.setPositiveButton(R.string.__res_0x7f1148b8, new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment$showBackAlertDialog$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                String string2;
                String string3;
                Editable text2 = this.a.AV().getText();
                if (text2 == null || (string3 = text2.toString()) == null || (string2 = StringsKt__StringsKt.trim((CharSequence) string3).toString()) == null) {
                    string2 = "";
                }
                GroupInfoEditFragment groupInfoEditFragment = this.a;
                int i3 = groupInfoEditFragment.w;
                if (i3 == 3) {
                    C06SA c06sa3 = groupInfoEditFragment.c;
                    if (c06sa3 != null) {
                        c06sa3.x(-1, new Intent().putExtra("group_desc", string2));
                        return;
                    }
                    return;
                }
                if (i3 != 2 && i3 != 4) {
                    return;
                }
                groupInfoEditFragment.zV(new ALambdaS161S1100000_36(groupInfoEditFragment, string2, 6));
            }
        });
        builder2.setNegativeButton(R.string.__res_0x7f11404b, new ACListenerS558S0100000_36(this, 6));
        builder2.create().showDmtDialog();
    }

    public final void JV() throws Resources.NotFoundException {
        int i = this.w;
        Conversation conversationLIZIZ = null;
        if (i == 4) {
            ((TextView) this.f10620m.getValue()).setText(getResources().getString(R.string.__res_0x7f114310));
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            ConversationModelImpl conversationModelImpl = this.s;
            if (conversationModelImpl != null) {
                conversationLIZIZ = conversationModelImpl.LIZIZ();
            }
            String strLJJJJIZL = GroupConfigsManager.LJJJJIZL(conversationLIZIZ);
            if (TextUtils.isEmpty(strLJJJJIZL)) {
                strLJJJJIZL = getResources().getString(R.string.__res_0x7f114320);
                Intrinsics.checkNotNullExpressionValue(strLJJJJIZL, "getString(...)");
            }
            AV().setHint(strLJJJJIZL);
        } else if (i != 2 && i != 3) {
            ((TextView) this.f10620m.getValue()).setText(getResources().getString(R.string.__res_0x7f11120b));
            GroupConfigsManager groupConfigsManager2 = GroupConfigsManager.LIZ;
            ConversationModelImpl conversationModelImpl2 = this.s;
            if (conversationModelImpl2 != null) {
                conversationLIZIZ = conversationModelImpl2.LIZIZ();
            }
            String strLJJJJ = GroupConfigsManager.LJJJJ(conversationLIZIZ);
            if (TextUtils.isEmpty(strLJJJJ)) {
                strLJJJJ = getResources().getString(R.string.__res_0x7f11120e);
                Intrinsics.checkNotNullExpressionValue(strLJJJJ, "getString(...)");
            }
            AV().setHint(strLJJJJ);
        } else {
            ((TextView) this.f10620m.getValue()).setText(getResources().getString(R.string.__res_0x7f1140d9));
            GroupConfigsManager groupConfigsManager3 = GroupConfigsManager.LIZ;
            ConversationModelImpl conversationModelImpl3 = this.s;
            if (conversationModelImpl3 != null) {
                conversationLIZIZ = conversationModelImpl3.LIZIZ();
            }
            String strLJJJJIZL2 = GroupConfigsManager.LJJJJIZL(conversationLIZIZ);
            if (TextUtils.isEmpty(strLJJJJIZL2)) {
                strLJJJJIZL2 = getResources().getString(R.string.__res_0x7f114320);
                Intrinsics.checkNotNullExpressionValue(strLJJJJIZL2, "getString(...)");
            }
            AV().setHint(strLJJJJIZL2);
        }
        ((TextView) this.o.getValue()).setText(CV());
        if (this.w == 4) {
            ((View) this.n.getValue()).setVisibility(4);
        } else {
            ((View) this.n.getValue()).setVisibility(0);
        }
        if (this.w == 1) {
            ViewGroup.LayoutParams layoutParams = getTitleBar().getLayoutParams();
            layoutParams.height = UExKt.LIZIZ(44);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getTitleBar(), layoutParams);
            EV().setGravity(80);
            AV().setBackground(ResUtilKt.getDrawable(R.drawable.im_bg_group_announcement_edit_new));
            int iLIZIZ = UExKt.LIZIZ(12);
            AV().setPadding(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
            getTitleBar().setTitle(R.string.__res_0x7f1140fe);
            getTitleBar().setRightText(R.string.__res_0x7f113d5f);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int uV(int i) {
        int height;
        if (((Number) this.y.getValue()).intValue() > 0) {
            height = ((Number) this.y.getValue()).intValue();
        } else {
            height = EV().getHeight();
        }
        return (int) ((i + ((Number) this.x.getValue()).floatValue()) - height);
    }

    public final void zV(Function1<? super Integer, Unit> function1) {
        String strLIZ = C0FQE.LIZ();
        if (strLIZ == null) {
            strLIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupAnnEditActivity checkPermission: ");
        sb.append(this.r);
        sb.append(", ");
        sb.append(strLIZ);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        if (this.r == null || strLIZ == null) {
            return;
        }
        if (ConversationExtKt.LLILL(C1723450uqC.LIZ().LJII(this.r))) {
            function1.invoke(Integer.valueOf(GroupRole.OWNER.getValue()));
            return;
        }
        String str = this.r;
        Intrinsics.checkNotNull(str);
        function1.invoke(Integer.valueOf(C397250Fb6.LIZIZ(str, strLIZ)));
    }

    public final void GV(Integer num, final String desc) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupAnnEditActivity saveGroupDesc: ");
        sb.append(num);
        sb.append(", ");
        sb.append(this.r);
        sb.append(", ");
        sb.append(desc);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        int value = GroupRole.OWNER.getValue();
        if (num != null && value == num.intValue()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            getStatusView().showLoading();
            ConversationModelImpl conversationModelImpl = this.s;
            if (conversationModelImpl != null) {
                final String str = this.r;
                AbstractC1834280xix<Conversation> abstractC1834280xix = new AbstractC1834280xix<Conversation>(str) { // from class: X.0xil
                    @Override // X.AbstractC1834280xix
                    public final C1834290xiy LIZ() {
                        return new C1834290xiy("v1/conversation/set_core_info", jCurrentTimeMillis, "desc", "GroupInfoEditFragment", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, desc)));
                    }

                    @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        String strRelease;
                        super.onFailure(iMError);
                        this.b.getStatusView().setVisibility(8);
                        StringBuilder sb2 = new StringBuilder("GroupAnnEditActivity onFailure: ");
                        if (iMError != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(iMError.getCode());
                            sb3.append(", ");
                            sb3.append(iMError.getStatus());
                            sb3.append(", ");
                            sb3.append(iMError.getCheck());
                            sb3.append(", ");
                            sb3.append(iMError.getStatusMsg());
                            sb3.append(", ");
                            sb3.append(iMError.getCheckMsg());
                            strRelease = StringBuilderCache.release(sb3);
                        } else {
                            strRelease = null;
                        }
                        sb2.append(strRelease);
                        CrashlyticsWrapper.log(sb2.toString());
                        C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                    }

                    @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj) {
                        String desc2;
                        ConversationCoreInfo coreInfo;
                        Conversation conversation = (Conversation) obj;
                        super.onSuccess(conversation);
                        this.b.getStatusView().setVisibility(8);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("GroupAnnEditActivity onSuccess: ");
                        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                            desc2 = coreInfo.getDesc();
                        } else {
                            desc2 = null;
                        }
                        sb2.append(desc2);
                        CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
                        if (conversation != null) {
                            GroupInfoEditFragment groupInfoEditFragment = this.b;
                            C1745020vOz.LIZLLL(C1740710vI2.LIZJ(), R.string.__res_0x7f11417c);
                            String str2 = groupInfoEditFragment.f10621t;
                            if (str2 != null && Intrinsics.areEqual(str2, "live_fans_group")) {
                                C06SA c06sa = groupInfoEditFragment.c;
                                if (c06sa != null) {
                                    c06sa.x(-9999, null);
                                    return;
                                }
                                return;
                            }
                            C06SA c06sa2 = groupInfoEditFragment.c;
                            if (c06sa2 == null) {
                                return;
                            }
                            c06sa2.x(-9998, conversation);
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(desc, "desc");
                conversationModelImpl.LJIJJ().q0(desc, abstractC1834280xix);
                return;
            }
            return;
        }
        CrashlyticsWrapper.log("GroupAnnEditActivity not group owner");
        C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f1140d8, 0, 12);
    }

    public final void HV(final String str, final boolean z) {
        int i;
        int i2;
        if (z) {
            i = R.string.__res_0x7f111209;
            i2 = R.string.__res_0x7f11120a;
        } else {
            i = R.string.__res_0x7f111213;
            i2 = R.string.__res_0x7f111217;
        }
        if (this.w == 1) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title(i);
            duxAlertDialogBuilder.LJIILIIL(i2, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment$showSaveAlertDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                    num.intValue();
                    Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
                    GroupInfoEditFragment groupInfoEditFragment = this.this$0;
                    if (groupInfoEditFragment.w == 1 && C1748690vUu.LIZ(groupInfoEditFragment.r)) {
                        new C1854550yFe();
                        String str2 = this.this$0.r;
                        Intrinsics.checkNotNull(str2);
                        C1854550yFe.LJIIJ(str2, this.this$0.u, z);
                    }
                    GroupInfoEditFragment groupInfoEditFragment2 = this.this$0;
                    groupInfoEditFragment2.zV(new ALambdaS20S1110000_36(groupInfoEditFragment2, str, z, 1));
                    return Unit.INSTANCE;
                }
            });
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.show();
            return;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        builder.setMessage(i);
        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(i2, new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment$showSaveAlertDialog$2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                GroupInfoEditFragment groupInfoEditFragment = this.a;
                if (groupInfoEditFragment.w == 1 && C1748690vUu.LIZ(groupInfoEditFragment.r)) {
                    new C1854550yFe();
                    String str2 = this.a.r;
                    Intrinsics.checkNotNull(str2);
                    C1854550yFe.LJIIJ(str2, this.a.u, z);
                }
                GroupInfoEditFragment groupInfoEditFragment2 = this.a;
                groupInfoEditFragment2.zV(new ALambdaS20S1110000_36(groupInfoEditFragment2, str, z, 2));
            }
        });
        builder.create().showDmtDialog();
    }

    public GroupInfoEditFragment(C06SA c06sa, InterfaceC1834850xjs interfaceC1834850xjs) {
        super(c06sa, interfaceC1834850xjs);
        this.g = new LinkedHashMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 355));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 349));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 348));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 353));
        this.f10620m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 354));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 352));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 351));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 350));
        this.w = 1;
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(558));
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 347));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getTitleBar().setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xiZ
            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                C1749930vWu.LIZJ(this.LIZ.getActivity(), this.LIZ.AV());
                ImTextTitleBar titleBar = this.LIZ.getTitleBar();
                final GroupInfoEditFragment groupInfoEditFragment = this.LIZ;
                TimonTransmit.android_view_View_postDelayed(titleBar, new Runnable() { // from class: X.0xia
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        groupInfoEditFragment.onBackPressed();
                    }
                }, 200L);
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                String string;
                String string2;
                GroupInfoEditFragment groupInfoEditFragment = this.LIZ;
                KeyboardUtils.dismissKeyboard(groupInfoEditFragment.getView());
                groupInfoEditFragment.AV().clearFocus();
                GroupInfoEditFragment groupInfoEditFragment2 = this.LIZ;
                Editable text = groupInfoEditFragment2.AV().getText();
                if (text == null || (string2 = text.toString()) == null || (string = StringsKt__StringsKt.trim((CharSequence) string2).toString()) == null) {
                    string = "";
                }
                if (!TextUtils.equals(groupInfoEditFragment2.q, string)) {
                    int i = groupInfoEditFragment2.w;
                    if (i == 3) {
                        C06SA c06sa = groupInfoEditFragment2.c;
                        if (c06sa != null) {
                            c06sa.x(-1, new Intent().putExtra("group_desc", string));
                            return;
                        }
                        return;
                    }
                    if (i != 2 && i != 4) {
                        String strLIZIZ = C0MS0.LIZIZ(string);
                        if (strLIZIZ != null && strLIZIZ.length() != 0) {
                            groupInfoEditFragment2.HV(string, false);
                            return;
                        } else {
                            groupInfoEditFragment2.HV("", true);
                            return;
                        }
                    }
                    groupInfoEditFragment2.zV(new ALambdaS161S1100000_36(groupInfoEditFragment2, string, 5));
                }
            }
        });
        AV().addTextChangedListener(new TextWatcher() { // from class: X.0xeH
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                this.a.updateTitleBar();
                this.a.IV();
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                GroupInfoEditFragment groupInfoEditFragment = this.a;
                Editable text = groupInfoEditFragment.AV().getText();
                if (text != null && text.length() > groupInfoEditFragment.BV()) {
                    C1745020vOz.LIZJ(C1740710vI2.LIZJ(), groupInfoEditFragment.getString(R.string.__res_0x7f111211), 12);
                    int selectionEnd = Selection.getSelectionEnd(text);
                    CharSequence charSequenceSubstring = text.toString().substring(0, groupInfoEditFragment.BV());
                    Intrinsics.checkNotNullExpressionValue(charSequenceSubstring, "substring(...)");
                    DmtEditText dmtEditTextAV = groupInfoEditFragment.AV();
                    if (C404880FnP.LIZIZ) {
                        charSequenceSubstring = EmojiServiceProxy.get().LJIL(groupInfoEditFragment.AV(), charSequenceSubstring);
                    }
                    dmtEditTextAV.setText(charSequenceSubstring);
                    Editable text2 = groupInfoEditFragment.AV().getText();
                    if (text2 != null) {
                        if (selectionEnd > text2.length()) {
                            selectionEnd = text2.length();
                        }
                        Selection.setSelection(text2, selectionEnd);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.n.getValue(), new ACListenerS40S0100000_2(this, 2625));
        TimonTransmit.android_view_View_postDelayed(AV(), new Runnable() { // from class: X.0xid
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.AV().requestFocus();
                C1749930vWu.LJI(0, this.a.AV());
            }
        }, 200L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupAnnEditActivity onCreate: conversationId=");
        sb.append(this.r);
        sb.append(", rawEditInfo=");
        sb.append(this.q);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        Intent intent = requireActivity().getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("schema_link");
        } else {
            stringExtra = null;
        }
        String str = C1848800y6N.LIZ;
        String str2 = this.u;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("enter_from", str2);
        if (stringExtra != null && stringExtra.length() != 0) {
            linkedHashMap.put("schema_link", stringExtra);
        }
        C1866710yZG.LJFF("group_notice_button_edit", linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0xim] */
    public final void FV(Integer num, String notice, boolean z) {
        Conversation conversationLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupAnnEditActivity saveAnnouncementReal: ");
        sb.append(num);
        sb.append(", ");
        sb.append(this.r);
        sb.append(", ");
        sb.append(notice);
        sb.append(", ");
        sb.append(z);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        ConversationModelImpl conversationModelImpl = this.s;
        if (conversationModelImpl != null) {
            conversationLIZIZ = conversationModelImpl.LIZIZ();
        } else {
            conversationLIZIZ = null;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (!GroupConfigsManager.LJ(conversationLIZIZ)) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canEditGroupAnnouncement false role: ");
            sb2.append(num);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            ConversationExtKt.LLJJJJ(conversationLIZIZ, false);
            return;
        }
        getStatusView().showLoading();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ConversationModelImpl conversationModelImpl2 = this.s;
        if (conversationModelImpl2 != null) {
            final String str = this.r;
            ?? r1 = new AbstractC1834280xix<Conversation>(str) { // from class: X.0xim
                @Override // X.AbstractC1834280xix
                public final C1834290xiy LIZ() {
                    return new C1834290xiy("v1/conversation/set_core_info", jCurrentTimeMillis, "notice", "GroupInfoEditFragment", null);
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    String strRelease;
                    super.onFailure(iMError);
                    this.b.getStatusView().reset();
                    StringBuilder sb3 = new StringBuilder("GroupAnnEditActivity onFailure: ");
                    if (iMError != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(iMError.getCode());
                        sb4.append(", ");
                        sb4.append(iMError.getStatus());
                        sb4.append(", ");
                        sb4.append(iMError.getCheck());
                        sb4.append(", ");
                        sb4.append(iMError.getStatusMsg());
                        sb4.append(", ");
                        sb4.append(iMError.getCheckMsg());
                        strRelease = StringBuilderCache.release(sb4);
                    } else {
                        strRelease = null;
                    }
                    sb3.append(strRelease);
                    CrashlyticsWrapper.log(sb3.toString());
                    C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    String strRelease;
                    ConversationCoreInfo coreInfo;
                    Conversation conversation = (Conversation) obj;
                    super.onSuccess(conversation);
                    this.b.getStatusView().reset();
                    StringBuilder sb3 = new StringBuilder("GroupAnnEditActivity onSuccess: ");
                    if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(coreInfo.getExt().get("a:s_notice"));
                        sb4.append(", ");
                        sb4.append(coreInfo.getNotice());
                        strRelease = StringBuilderCache.release(sb4);
                    } else {
                        strRelease = null;
                    }
                    sb3.append(strRelease);
                    CrashlyticsWrapper.log(sb3.toString());
                    if (conversation != null) {
                        GroupInfoEditFragment groupInfoEditFragment = this.b;
                        C1745020vOz.LIZLLL(C1740710vI2.LIZJ(), R.string.__res_0x7f111218);
                        String str2 = groupInfoEditFragment.f10621t;
                        if (str2 != null && Intrinsics.areEqual(str2, "live_fans_group")) {
                            C06SA c06sa = groupInfoEditFragment.c;
                            if (c06sa != null) {
                                c06sa.x(-9999, null);
                                return;
                            }
                            return;
                        }
                        C06SA c06sa2 = groupInfoEditFragment.c;
                        if (c06sa2 == null) {
                            return;
                        }
                        c06sa2.x(-9998, conversation);
                    }
                }
            };
            Intrinsics.checkNotNullParameter(notice, "notice");
            conversationModelImpl2.LJIJJ().a0(notice, r1);
        }
    }
}
