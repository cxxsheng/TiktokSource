package com.ixigua.commonui.uikit.panel;

import X.C0B7D;
import X.C1CM8;
import X.C2353221GxJ;
import X.C2353231GxK;
import X.C2353251GxM;
import X.C2353301GxR;
import X.InterfaceC2353311GxS;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS211S0000000_51;
import Y.ACListenerS569S0100000_51;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.ixigua.commonui.uikit.basic.XGTextView;
import com.ixigua.commonui.uikit.dialog.XGAlertDialog;
import com.ixigua.commonui.uikit.panel.XGBottomMenuDialog;
import com.ixigua.commonui.view.dialog.SSDialog;
import com.ixigua.commonui.view.recyclerview.ExtendRecyclerView;
import com.ixigua.utility.JsonUtil;
import com.ixigua.utility.UtilityKotlinExtentionsKt;
import com.ixigua.videomanage.entity.CreateVideoItem;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class XGBottomMenuDialog extends SSDialog {
    public static final C2353301GxR Companion = new Object() { // from class: X.1GxR
    };
    public C2353221GxJ adapter;
    public final View.OnClickListener bottomMenuCancelListener;
    public final InterfaceC2353311GxS bottomMenuItemOptionListener;
    public final C2353251GxM builder;
    public final float dimAlpha;
    public final List<C2353231GxK> options;
    public C2353231GxK selectedOption;
    public final CharSequence title;

    public enum MenuOptionStyle {
        DEFAULT,
        DISABLED,
        ALERT
    }

    public final C2353251GxM getBuilder() {
        return this.builder;
    }

    private final ViewGroup createTitleLayout() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    private final void initView() {
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d43ff, (ViewGroup) null));
        setCancelClickListener();
        initRecyclerView();
    }

    private final void setCancelClickListener() {
        XGTextView xGTextView = (XGTextView) findViewById(R.id.b9o);
        if (xGTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(xGTextView, new ACListenerS19S0200000_6(xGTextView, this, 70));
            C1CM8.LIZ(xGTextView);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onContentChanged() {
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setDimAmount(this.dimAlpha);
        }
        super.onContentChanged();
    }

    private final View createTitleDivider() {
        View view = new View(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, UtilityKotlinExtentionsKt.getDpInt(0.5f)));
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0611a9));
        return view;
    }

    private final XGTextView createTitleText() throws Resources.NotFoundException {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709b1);
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        int dimensionPixelSize2 = context2.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709b0);
        Context context3 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
        XGTextView xGTextView = new XGTextView(context3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        xGTextView.setFontType(5);
        layoutParams.gravity = 1;
        layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(xGTextView, layoutParams);
        xGTextView.setFontType(5);
        xGTextView.setText(this.title);
        Context context4 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context4, "context");
        xGTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context4.getResources(), R.color.__res_0x7f060953));
        xGTextView.setGravity(17);
        xGTextView.setMaxLines(2);
        xGTextView.setEllipsize(TextUtils.TruncateAt.END);
        return xGTextView;
    }

    private final void initRecyclerView() {
        View viewFindViewById;
        List<C2353231GxK> list = this.options;
        if ((list == null || list.isEmpty()) && TextUtils.isEmpty(this.title)) {
            return;
        }
        C2353221GxJ c2353221GxJ = new C2353221GxJ(list);
        c2353221GxJ.a = new C0B7D() { // from class: X.1GxI
            @Override // X.C0B7D
            public final void LIZ(C2353231GxK c2353231GxK) {
                C2353181GxF c2353181GxF;
                CreateVideoItem createVideoItem;
                Context context;
                InterfaceC2353271GxO interfaceC2353271GxO;
                InterfaceC2353271GxO interfaceC2353271GxO2;
                Context context2;
                int i;
                Context context3;
                String str;
                if (c2353231GxK.LIZJ == XGBottomMenuDialog.MenuOptionStyle.DISABLED) {
                    return;
                }
                boolean z = true;
                if (!Intrinsics.areEqual(this.LIZ.selectedOption, c2353231GxK)) {
                    this.LIZ.selectOption(c2353231GxK);
                }
                InterfaceC2353311GxS interfaceC2353311GxS = this.LIZ.bottomMenuItemOptionListener;
                if (interfaceC2353311GxS != null) {
                    C2353291GxQ c2353291GxQ = (C2353291GxQ) interfaceC2353311GxS;
                    if (TextUtils.equals(c2353231GxK.LIZ, C2353241GxL.LIZIZ.LIZ)) {
                        CreateVideoItem createVideoItem2 = ((C2353181GxF) c2353291GxQ.LIZ.l0).d;
                        if (createVideoItem2 != null) {
                            String[] strArr = new String[14];
                            strArr[0] = "group_id";
                            strArr[1] = String.valueOf(createVideoItem2.mGroupId);
                            strArr[2] = "user_id";
                            strArr[3] = String.valueOf(((C2353181GxF) c2353291GxQ.LIZ.l0).e);
                            strArr[4] = "modify_from";
                            strArr[5] = "modify_button";
                            strArr[6] = "video_status";
                            strArr[7] = C2330241G3f.LIZ(((C2353181GxF) c2353291GxQ.LIZ.l0).d);
                            strArr[8] = "if_allow_modify";
                            CreateVideoItem createVideoItem3 = ((C2353181GxF) c2353291GxQ.LIZ.l0).d;
                            if (createVideoItem3.mEnableEdit) {
                                str = "yes";
                            } else {
                                str = "no";
                            }
                            strArr[9] = str;
                            strArr[10] = "enter_from";
                            strArr[11] = "content_management_list_page";
                            strArr[12] = "incentive_user";
                            strArr[13] = String.valueOf(createVideoItem3.mRewardProjectStatus);
                            C492601pB.onEvent("modify_my_video", JsonUtil.buildJsonObject(strArr));
                            CreateVideoItem createVideoItem4 = ((C2353181GxF) c2353291GxQ.LIZ.l0).d;
                            if (!createVideoItem4.mEnableEdit && !TextUtils.isEmpty(createVideoItem4.mNoEditReason)) {
                                InterfaceC838690WoS interfaceC838690WoSLIZ = C1345780l13.LIZ();
                                C2353181GxF c2353181GxF2 = (C2353181GxF) c2353291GxQ.LIZ.l0;
                                interfaceC838690WoSLIZ.showToast(c2353181GxF2.a, c2353181GxF2.d.mNoEditReason);
                            } else {
                                C2353181GxF c2353181GxF3 = (C2353181GxF) c2353291GxQ.LIZ.l0;
                                InterfaceC2353271GxO interfaceC2353271GxO3 = c2353181GxF3.f;
                                if (interfaceC2353271GxO3 != null) {
                                    interfaceC2353271GxO3.LIZIZ(c2353181GxF3.d);
                                }
                            }
                        }
                    } else if (TextUtils.equals(c2353231GxK.LIZ, C2353241GxL.LIZJ.LIZ)) {
                        C2353181GxF c2353181GxF4 = (C2353181GxF) c2353291GxQ.LIZ.l0;
                        if (c2353181GxF4.d != null && (context3 = c2353181GxF4.a) != null) {
                            C2208811BQe c2208811BQe = new C2208811BQe(context3, 0);
                            c2208811BQe.LIZJ(R.string.__res_0x7f115b9b);
                            C2208811BQe.LIZIZ(R.string.__res_0x7f115b98, 0, 6, c2208811BQe);
                            c2208811BQe.LIZ(3, R.string.__res_0x7f115b99, null);
                            c2208811BQe.LIZ(2, R.string.__res_0x7f115b9a, new ACListenerS569S0100000_51(c2353291GxQ, 21));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new XGAlertDialog(c2208811BQe));
                        }
                    } else if (TextUtils.equals(c2353231GxK.LIZ, C2353241GxL.LJIIIZ.LIZ)) {
                        C2353181GxF c2353181GxF5 = (C2353181GxF) c2353291GxQ.LIZ.l0;
                        CreateVideoItem createVideoItem5 = c2353181GxF5.d;
                        if (createVideoItem5 != null && c2353181GxF5.a != null) {
                            if (!createVideoItem5.mCanCancelVideoExclusive && !TextUtils.isEmpty(createVideoItem5.mCanNotCancelVideoExclusiveReason)) {
                                InterfaceC838690WoS interfaceC838690WoSLIZ2 = C1345780l13.LIZ();
                                C2353181GxF c2353181GxF6 = (C2353181GxF) c2353291GxQ.LIZ.l0;
                                interfaceC838690WoSLIZ2.showToast(c2353181GxF6.a, c2353181GxF6.d.mCanNotCancelVideoExclusiveReason);
                            } else {
                                Context context4 = ((C2353181GxF) c2353291GxQ.LIZ.l0).a;
                                C828390WUw c828390WUw = new C828390WUw(context4);
                                c828390WUw.LIZIZ = true;
                                c828390WUw.LIZJ = context4.getString(R.string.__res_0x7f114ea3);
                                c828390WUw.LIZLLL = Typeface.DEFAULT_BOLD;
                                String string = context4.getString(R.string.__res_0x7f114ea2);
                                Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(resId)");
                                c828390WUw.LJ = new C828410WUy(string, "", "", true);
                                c828390WUw.LJI = 17;
                                ACListenerS569S0100000_51 aCListenerS569S0100000_51 = new ACListenerS569S0100000_51(c2353291GxQ, 23);
                                c828390WUw.LJIIIIZZ = context4.getString(R.string.__res_0x7f114ea5);
                                c828390WUw.LJIIIZ = aCListenerS569S0100000_51;
                                ACListenerS569S0100000_51 aCListenerS569S0100000_512 = new ACListenerS569S0100000_51(c2353291GxQ, 22);
                                c828390WUw.LJIIJ = context4.getString(R.string.__res_0x7f114ea6);
                                c828390WUw.LJIIJJI = aCListenerS569S0100000_512;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(c828390WUw.LIZ());
                                C492601pB.onEvent("quit_exclusive_popup_show", "incentive_user", String.valueOf(((C2353181GxF) c2353291GxQ.LIZ.l0).d.mRewardProjectStatus));
                            }
                        }
                    } else if (TextUtils.equals(c2353231GxK.LIZ, C2353241GxL.LIZLLL.LIZ)) {
                        C2353181GxF c2353181GxF7 = (C2353181GxF) c2353291GxQ.LIZ.l0;
                        CreateVideoItem createVideoItem6 = c2353181GxF7.d;
                        if (createVideoItem6 != null && (context2 = c2353181GxF7.a) != null) {
                            if (createVideoItem6.mHasDYItemData && createVideoItem6.mDYStatus != 9) {
                                z = false;
                            }
                            C2208811BQe c2208811BQe2 = new C2208811BQe(context2, 0);
                            c2208811BQe2.LIZJ(R.string.__res_0x7f115b9e);
                            if (z) {
                                i = R.string.__res_0x7f115b9d;
                            } else {
                                i = R.string.__res_0x7f115b9c;
                            }
                            C2208811BQe.LIZIZ(i, 17, 4, c2208811BQe2);
                            c2208811BQe2.LIZ(3, R.string.__res_0x7f110cca, new ACListenerS211S0000000_51(4));
                            c2208811BQe2.LIZ(2, R.string.__res_0x7f11647a, new ACListenerS569S0100000_51(c2353291GxQ, 24));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new XGAlertDialog(c2208811BQe2));
                        }
                    } else if (TextUtils.equals(c2353231GxK.LIZ, C2353241GxL.LJ.LIZ)) {
                        C2353181GxF c2353181GxF8 = (C2353181GxF) c2353291GxQ.LIZ.l0;
                        CreateVideoItem createVideoItem7 = c2353181GxF8.d;
                        if (createVideoItem7 != null) {
                            InterfaceC2353271GxO interfaceC2353271GxO4 = c2353181GxF8.f;
                            if (interfaceC2353271GxO4 != null) {
                                interfaceC2353271GxO4.LJII(createVideoItem7);
                            }
                            C492601pB.onEvent("recover_my_video", "group_id", String.valueOf(((C2353181GxF) c2353291GxQ.LIZ.l0).d.mGroupId), "user_id", String.valueOf(((C2353181GxF) c2353291GxQ.LIZ.l0).e), "category_name", "content_management_list_page", "video_status", C2330241G3f.LIZ(((C2353181GxF) c2353291GxQ.LIZ.l0).d), "incentive_user", String.valueOf(((C2353181GxF) c2353291GxQ.LIZ.l0).d.mRewardProjectStatus));
                        }
                    } else if (TextUtils.equals(c2353231GxK.LIZ, C2353241GxL.LJI.LIZ)) {
                        C2353181GxF c2353181GxF9 = (C2353181GxF) c2353291GxQ.LIZ.l0;
                        CreateVideoItem createVideoItem8 = c2353181GxF9.d;
                        if (createVideoItem8 != null && c2353181GxF9.a != null && (interfaceC2353271GxO2 = c2353181GxF9.f) != null) {
                            interfaceC2353271GxO2.LJ(createVideoItem8, c2353181GxF9.i);
                        }
                    } else if (TextUtils.equals(c2353231GxK.LIZ, C2353241GxL.LJII.LIZ)) {
                        C2353181GxF c2353181GxF10 = (C2353181GxF) c2353291GxQ.LIZ.l0;
                        CreateVideoItem createVideoItem9 = c2353181GxF10.d;
                        if (createVideoItem9 != null && c2353181GxF10.a != null && (interfaceC2353271GxO = c2353181GxF10.f) != null) {
                            interfaceC2353271GxO.LIZJ(createVideoItem9);
                        }
                    } else if (TextUtils.equals(c2353231GxK.LIZ, C2353241GxL.LJIIIIZZ.LIZ) && (createVideoItem = (c2353181GxF = (C2353181GxF) c2353291GxQ.LIZ.l0).d) != null && (context = c2353181GxF.a) != null) {
                        if (createVideoItem.mHasDYItemData && createVideoItem.mDYStatus != 9) {
                            C2208811BQe c2208811BQe3 = new C2208811BQe(context, 0);
                            c2208811BQe3.LIZJ(R.string.__res_0x7f115b96);
                            c2208811BQe3.LIZLLL = ((C2353181GxF) c2353291GxQ.LIZ.l0).a.getResources().getString(R.string.__res_0x7f114e9c);
                            c2208811BQe3.LJ = 17;
                            c2208811BQe3.LJFF = false;
                            c2208811BQe3.LIZ(3, R.string.__res_0x7f110cca, null);
                            c2208811BQe3.LIZ(2, R.string.__res_0x7f1101fc, new ACListenerS569S0100000_51(c2353291GxQ, 25));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new XGAlertDialog(c2208811BQe3));
                        } else {
                            C2208811BQe c2208811BQe4 = new C2208811BQe(context, 0);
                            C2208811BQe.LIZIZ(R.string.__res_0x7f115b96, 0, 6, c2208811BQe4);
                            c2208811BQe4.LIZ(3, R.string.__res_0x7f110cca, null);
                            c2208811BQe4.LIZ(2, R.string.__res_0x7f1101fc, new ACListenerS569S0100000_51(c2353291GxQ, 26));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new XGAlertDialog(c2208811BQe4));
                        }
                    }
                }
                this.LIZ.dismiss();
            }
        };
        this.adapter = c2353221GxJ;
        ExtendRecyclerView extendRecyclerView = (ExtendRecyclerView) findViewById(R.id.di3);
        if (extendRecyclerView != null) {
            if (extendRecyclerView.getVisibility() == 0 && (viewFindViewById = findViewById(R.id.f_x)) != null) {
                UtilityKotlinExtentionsKt.setVisibilityVisible(viewFindViewById);
            }
            extendRecyclerView.setHasFixedSize(true);
            extendRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            extendRecyclerView.setAdapter(this.adapter);
            initTitle(extendRecyclerView);
        }
    }

    @Override // com.ixigua.commonui.view.dialog.SSDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    public XGBottomMenuDialog(C2353251GxM c2353251GxM) {
        super(c2353251GxM.LJ, R.style.__res_0x7f120cce);
        this.builder = c2353251GxM;
        this.bottomMenuItemOptionListener = c2353251GxM.LIZ;
        this.bottomMenuCancelListener = null;
        this.options = c2353251GxM.LIZIZ;
        this.selectedOption = c2353251GxM.LIZJ;
        this.title = null;
        this.dimAlpha = c2353251GxM.LIZLLL;
    }

    private final void initTitle(ExtendRecyclerView extendRecyclerView) {
        if (TextUtils.isEmpty(this.title)) {
            return;
        }
        ViewGroup viewGroupCreateTitleLayout = createTitleLayout();
        viewGroupCreateTitleLayout.addView(createTitleText());
        viewGroupCreateTitleLayout.addView(createTitleDivider());
        extendRecyclerView.addHeaderView(viewGroupCreateTitleLayout);
    }

    public final boolean selectOption(C2353231GxK c2353231GxK) {
        C2353231GxK c2353231GxK2 = this.selectedOption;
        if (c2353231GxK2 == null) {
            return false;
        }
        c2353231GxK2.LJ = false;
        c2353231GxK.LJ = true;
        this.selectedOption = c2353231GxK;
        C2353221GxJ c2353221GxJ = this.adapter;
        if (c2353221GxJ != null) {
            c2353221GxJ.notifyDataSetChanged();
        }
        return true;
    }

    public final boolean selectOption(String str) {
        String str2;
        C2353231GxK c2353231GxK = this.selectedOption;
        Object obj = null;
        if (c2353231GxK != null) {
            str2 = c2353231GxK.LIZIZ;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, str)) {
            return true;
        }
        Iterator<T> it = this.options.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C2353231GxK) next).LIZIZ, str)) {
                obj = next;
                break;
            }
        }
        C2353231GxK c2353231GxK2 = (C2353231GxK) obj;
        if (c2353231GxK2 != null) {
            return selectOption(c2353231GxK2);
        }
        return false;
    }

    public final boolean selectOption(int i) {
        if (i < 0 || i >= this.options.size() || CollectionsKt___CollectionsKt.indexOf((List<? extends C2353231GxK>) this.options, this.selectedOption) == i || !selectOption(this.options.get(i))) {
            return false;
        }
        return true;
    }
}
