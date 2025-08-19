package com.ss.android.ugc.aweme.following.ui.moreOption;

import X.AbstractC793230UxK;
import X.AbstractViewOnClickListenerC19455010xF;
import X.C10Z9;
import X.C1273204rn;
import X.C19453210wx;
import X.C19455510xK;
import X.C19455710xM;
import X.C2256591DDy;
import X.C774660UKf;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.utils.DuxAccessibilityUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.ui.moreOption.factory.ItemFactoryType;
import com.ss.android.ugc.aweme.following.ui.moreOption.option.CancelFollowOption;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MoreOptionDialog extends BottomSheetDialogFragment implements InterfaceC2256481DDn {
    public static final C10Z9 Companion = new Object() { // from class: X.10Z9
    };
    public C19455710xM param;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public Function0<Unit> onDismissListener = AFLambdaS336S0000000_38.get$arr$(322);
    public List<Class<? extends AbstractViewOnClickListenerC19455010xF>> cardItemList = new ArrayList();
    public List<Class<? extends AbstractViewOnClickListenerC19455010xF>> sectionItemList = new ArrayList();

    private final void initData() {
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    public final void setOnDismissListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDismissListener = listener;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.onDismissListener.invoke();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        return (BottomSheetDialog) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(new ALambdaS869S0100000_38(this, 330), new ALambdaS869S0100000_38(this, 331));
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final void initView(View view) {
        ItemFactoryType itemFactoryType = ItemFactoryType.CardItemFactory;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AbstractC793230UxK abstractC793230UxKLIZ = C774660UKf.LIZ(itemFactoryType, context);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c4__res_0x7f0a186e);
        List<Class<? extends AbstractViewOnClickListenerC19455010xF>> list = this.cardItemList;
        C19455710xM c19455710xM = this.param;
        C19455710xM c19455710xM2 = null;
        if (c19455710xM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("param");
            c19455710xM = null;
        }
        abstractC793230UxKLIZ.LIZIZ(C19455510xK.LIZ(list, c19455710xM), viewGroup);
        ItemFactoryType itemFactoryType2 = ItemFactoryType.ListItemFactory;
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        AbstractC793230UxK abstractC793230UxKLIZ2 = C774660UKf.LIZ(itemFactoryType2, context2);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oyk);
        List<Class<? extends AbstractViewOnClickListenerC19455010xF>> list2 = this.sectionItemList;
        C19455710xM c19455710xM3 = this.param;
        if (c19455710xM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("param");
            c19455710xM3 = null;
        }
        abstractC793230UxKLIZ2.LIZIZ(C19455510xK.LIZ(list2, c19455710xM3), viewGroup2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("list length");
        List<Class<? extends AbstractViewOnClickListenerC19455010xF>> list3 = this.sectionItemList;
        C19455710xM c19455710xM4 = this.param;
        if (c19455710xM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("param");
            c19455710xM4 = null;
        }
        sb.append(((ArrayList) C19455510xK.LIZ(list3, c19455710xM4)).size());
        StringBuilderCache.release(sb);
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(CancelFollowOption.class);
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        AbstractC793230UxK abstractC793230UxKLIZ3 = C774660UKf.LIZ(itemFactoryType2, context3);
        ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c2f);
        C19455710xM c19455710xM5 = this.param;
        if (c19455710xM5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("param");
        } else {
            c19455710xM2 = c19455710xM5;
        }
        abstractC793230UxKLIZ3.LIZIZ(C19455510xK.LIZ(listListOf, c19455710xM2), viewGroup3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cancel_btn), new ACListenerS40S0100000_2(this, 2240));
        DuxAccessibilityUtil duxAccessibilityUtil = DuxAccessibilityUtil.INSTANCE;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.cancel_btn);
        String string = getString(R.string.__res_0x7f116470);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxAccessibilityUtil.setButtonAccessibilityDelegate(view_$_findCachedViewById, string);
        ((ImageView) _$_findCachedViewById(R.id.hfb)).setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.param == null) {
            dismissAllowingStateLoss();
            return;
        }
        initView(view);
        initData();
        C19455710xM c19455710xM = this.param;
        if (c19455710xM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("param");
            c19455710xM = null;
        }
        setRemarkNameAuxText(view, c19455710xM.LIZLLL);
    }

    private final void setRemarkNameAuxText(View view, User user) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyo)).setText(UserNameUtils.LIZIZ(user, ""));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f113a78));
        sb.append(C19453210wx.LIZIZ(user));
        String strRelease = StringBuilderCache.release(sb);
        if (TextUtils.isEmpty(UserNameUtils.LIZLLL(user))) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyq)).setText(strRelease);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp).setVisibility(8);
            return;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp)).setText(getString(R.string.__res_0x7f11322c, user.getNickname()));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyq);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("  |  ");
        sb2.append(strRelease);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(ResUtilKt.getColor(R.color.__res_0x7f062425)), 2, 3, 33);
        textView.setText(spannableString);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp).setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2aad, viewGroup, false);
    }

    public final void setParam(C19455710xM itemParam, List<? extends Class<? extends AbstractViewOnClickListenerC19455010xF>> cardList, List<? extends Class<? extends AbstractViewOnClickListenerC19455010xF>> itemList) {
        Intrinsics.checkNotNullParameter(itemParam, "itemParam");
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.param = itemParam;
        this.cardItemList.clear();
        this.cardItemList.addAll(cardList);
        this.sectionItemList.clear();
        this.sectionItemList.addAll(itemList);
    }
}
