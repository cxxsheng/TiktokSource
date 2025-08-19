package com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup;

import X.C1446705eg;
import X.C1446805eh;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.MemberLimitDataResponse;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.exview.ImImageView;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ChooseMemberLimitFragment extends BottomSheetDialogFragment implements SceneInterface {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public List<ChooseMemberLimitData> chooseMemberLimitData;
    public ChooseMemberLimitData chosenItem;
    public Function1<? super ChooseMemberLimitData, Unit> dismissCallBack;
    public static final C1446805eh Companion = new Object() { // from class: X.05eh
    };
    public static final String TAG_CHOOSE_MEMBER_LIMIT = "TAG_CHOOSE_MEMBER_LIMIT";
    public static final String KEY_MENU_LIST = "MENU_LIST";
    public static final String KEY_CHOSEN = "CHOSEN";

    public final int getContentResId() {
        return R.layout.__res_0x7f0d16b2;
    }

    public final int getRoundCornerResId() {
        return R.layout.__res_0x7f0d1b38;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/create/publc/servicegroup/ChooseMemberLimitFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChooseMemberLimitFragment";
    }

    public final Function1<ChooseMemberLimitData, Unit> getDismissCallBack() {
        return this.dismissCallBack;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static class InnerDialog extends BaseBottomShareDialog {
        public final Lazy behavior$delegate;

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
        @Deprecated(message = "不走这里")
        public int getContentResId() {
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        public final BottomSheetBehavior<ViewGroup> getBehavior() {
            return (BottomSheetBehavior) this.behavior$delegate.getValue();
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onStart() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_group_impl_business_create_publc_servicegroup_ChooseMemberLimitFragment$InnerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            BottomSheetBehavior<ViewGroup> behavior = getBehavior();
            if (behavior != null) {
                behavior.setState(3);
            }
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_group_impl_business_create_publc_servicegroup_ChooseMemberLimitFragment$InnerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseBottomShareDialog baseBottomShareDialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(baseBottomShareDialog);
            }
            super.onStart();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(Context context) {
            super(context, R.style.__res_0x7f1208c9);
            Intrinsics.checkNotNullParameter(context, "context");
            this.behavior$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 288));
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            BottomSheetBehavior bottomSheetBehaviorFrom;
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
            }
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 400.0f);
            if (viewFindViewById != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
                bottomSheetBehaviorFrom.setPeekHeight(iDip2Px);
                bottomSheetBehaviorFrom.setState(3);
            }
            Window window = getWindow();
            if (window != null) {
                window.setLayout(-1, iDip2Px);
                window.setGravity(80);
                window.getAttributes().gravity = 80;
            }
        }
    }

    public final void setDismissCallBack(Function1<? super ChooseMemberLimitData, Unit> function1) {
        this.dismissCallBack = function1;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new InnerDialog(context);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function1<? super ChooseMemberLimitData, Unit> function1 = this.dismissCallBack;
        if (function1 != null) {
            function1.invoke(this.chosenItem);
        }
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

    public final void selectItem(View itemView) {
        ChooseMemberLimitData chooseMemberLimitData;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Object tag = itemView.getTag();
        if (tag instanceof ChooseMemberLimitData) {
            chooseMemberLimitData = (ChooseMemberLimitData) tag;
        } else {
            chooseMemberLimitData = null;
        }
        clearAllSelectExcept((LinearLayout) _$_findCachedViewById(R.id.e2_), itemView);
        ((ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nhz)).setVisibility(0);
        this.chosenItem = chooseMemberLimitData;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initView(android.view.View r12) {
        /*
            r11 = this;
            java.lang.String r0 = "root"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r0 = 2131367927(0x7f0a17f7, float:1.835579E38)
            android.view.View r2 = r11._$_findCachedViewById(r0)
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 2580(0xa14, float:3.615E-42)
            r1.<init>(r11, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData r0 = r11.chosenItem
            r7 = 1
            r6 = 0
            r5 = 0
            if (r0 != 0) goto L44
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData> r0 = r11.chooseMemberLimitData
            if (r0 == 0) goto Le3
            java.util.Iterator r3 = r0.iterator()
        L25:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Le0
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData r1 = (com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData) r1
            boolean r0 = r1.getDefaultShow()
            if (r0 == 0) goto L25
            boolean r0 = r1.isEnable()
            if (r0 == 0) goto L25
        L3e:
            com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData r2 = (com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData) r2
            if (r2 == 0) goto Le3
            r11.chosenItem = r2
        L44:
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData> r0 = r11.chooseMemberLimitData
            if (r0 == 0) goto Le7
            java.util.Iterator r10 = r0.iterator()
            r8 = 0
        L4d:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Le7
            java.lang.Object r0 = r10.next()
            int r9 = r8 + 1
            if (r8 >= 0) goto L5e
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L5e:
            com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData r0 = (com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData) r0
            r4 = 2131371263(0x7f0a24ff, float:1.8362556E38)
            android.view.View r3 = r11._$_findCachedViewById(r4)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            android.view.View r2 = r11.generateChooseItem(r0)
            java.lang.Object r1 = r2.getTag()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData
            if (r0 == 0) goto Lde
            com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData r1 = (com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData) r1
            if (r1 == 0) goto Lde
            java.lang.String r1 = r1.getGroupType()
        L7d:
            com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData r0 = r11.chosenItem
            if (r0 == 0) goto Ldc
            java.lang.String r0 = r0.getGroupType()
        L85:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8e
            r11.selectItem(r2)
        L8e:
            r3.addView(r2)
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData> r0 = r11.chooseMemberLimitData
            if (r0 == 0) goto Lda
            int r0 = r0.size()
        L99:
            int r0 = r0 - r7
            if (r8 >= r0) goto Ld7
            android.view.View r4 = r11._$_findCachedViewById(r4)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            android.view.View r3 = new android.view.View
            android.content.Context r0 = r11.getContext()
            r3.<init>(r0)
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r0 = -1
            r2.<init>(r0, r7)
            r0 = 16
            int r1 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
            r0 = 6
            int r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
            r2.setMargins(r1, r0, r5, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
            android.content.Context r0 = r3.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131099890(0x7f0600f2, float:1.7812146E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            r3.setBackgroundColor(r0)
            r4.addView(r3)
        Ld7:
            r8 = r9
            goto L4d
        Lda:
            r0 = 0
            goto L99
        Ldc:
            r0 = r6
            goto L85
        Lde:
            r1 = r6
            goto L7d
        Le0:
            r2 = r6
            goto L3e
        Le3:
            r11.chosenItem = r6
            goto L44
        Le7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup.ChooseMemberLimitFragment.initView(android.view.View):void");
    }

    public final View generateChooseItem(ChooseMemberLimitData itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d18ee, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
        if (textView != null) {
            textView.setText(itemData.getTitle());
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wlc);
        List<C1446705eg> rules = itemData.getRules();
        if (rules != null) {
            for (C1446705eg c1446705eg : rules) {
                if (viewGroup != null) {
                    Context context = viewInflate.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    DuxTextView duxTextView = new DuxTextView(context, null, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new LinearLayout.LayoutParams(-1, -2));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("- ");
                    sb.append(c1446705eg.LIZ());
                    duxTextView.setText(StringBuilderCache.release(sb));
                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getContext().getResources(), R.color.__res_0x7f060198));
                    duxTextView.setTextSize(1, 14.0f);
                    IMViewExtKt.LJ(duxTextView, DuxUnitExtensionKt.dp2px(5));
                    viewGroup.addView(duxTextView);
                }
                String strLIZIZ = c1446705eg.LIZIZ();
                if (strLIZIZ != null && strLIZIZ.length() != 0 && viewGroup != null) {
                    Context context2 = viewInflate.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    DuxTextView duxTextView2 = new DuxTextView(context2, null, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, new LinearLayout.LayoutParams(-1, -2));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("  ");
                    sb2.append(c1446705eg.LIZIZ());
                    duxTextView2.setText(StringBuilderCache.release(sb2));
                    duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView2.getContext().getResources(), R.color.__res_0x7f060187));
                    duxTextView2.setTextSize(1, 13.0f);
                    IMViewExtKt.LJ(duxTextView2, DuxUnitExtensionKt.dp2px(5));
                    viewGroup.addView(duxTextView2);
                }
            }
        }
        viewInflate.setTag(itemData);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS16S0200000_2(this, viewInflate, 680));
        return viewInflate;
    }

    public final void clearAllSelectExcept(LinearLayout contentLl, View exceptItemView) {
        ImImageView imImageView;
        Intrinsics.checkNotNullParameter(contentLl, "contentLl");
        Intrinsics.checkNotNullParameter(exceptItemView, "exceptItemView");
        int childCount = contentLl.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(contentLl, i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            if (!Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, exceptItemView) && (imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.nhz)) != null) {
                imImageView.setVisibility(4);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        List<ChooseMemberLimitData> menuList;
        Serializable serializable2;
        MemberLimitDataResponse memberLimitDataResponse;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        ChooseMemberLimitData chooseMemberLimitData = null;
        if (arguments != null) {
            serializable = arguments.getSerializable(KEY_MENU_LIST);
        } else {
            serializable = null;
        }
        if ((serializable instanceof MemberLimitDataResponse) && (memberLimitDataResponse = (MemberLimitDataResponse) serializable) != null) {
            menuList = memberLimitDataResponse.getMenuList();
        } else {
            menuList = null;
        }
        this.chooseMemberLimitData = menuList;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable2 = arguments2.getSerializable(KEY_CHOSEN);
        } else {
            serializable2 = null;
        }
        if (serializable2 instanceof ChooseMemberLimitData) {
            chooseMemberLimitData = (ChooseMemberLimitData) serializable2;
        }
        this.chosenItem = chooseMemberLimitData;
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getRoundCornerResId(), viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d0e)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getContentResId(), viewGroup2, true);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
