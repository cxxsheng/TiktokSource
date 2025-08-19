package com.ss.android.ugc.aweme.share.socialpanel.dialog;

import X.AbstractC1069140dor;
import X.AnonymousClass1164;
import X.C0W1N;
import X.C1093850eSi;
import X.C1433005cT;
import X.C1837340xnt;
import X.C1856210yIK;
import X.C1866710yZG;
import X.C20657915lm;
import X.C817760Vvn;
import X.C959250axc;
import X.InterfaceC1147480frD;
import X.InterfaceC821760W5j;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS129S0100000_42;
import android.app.Dialog;
import android.content.ClipData;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.IMShareCopyPanelTextConfig;
import com.ss.android.ugc.aweme.experiment.ShareCopySortSettings;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.commentpanel.CommentQQChannelModel;
import com.ss.android.ugc.aweme.share.commentpanel.CommentQZoneChannelModel;
import com.ss.android.ugc.aweme.share.commentpanel.CommentWeChatChannelModel;
import com.ss.android.ugc.aweme.share.commentpanel.CommentWechatMomentChannelModel;
import com.ss.android.ugc.aweme.share.commentpanel.CommentWeiboChannelModel;
import com.ss.android.ugc.aweme.share.commentpanel.CopyChannelModel;
import com.ss.android.ugc.aweme.share.commentpanel.OutSideModel;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.LinkShareToThirdDialogFragment;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class LinkShareToThirdDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1856210yIK Companion = new C1856210yIK();
    public static final String KEY_COPIED_LINK = "key_copied_link";
    public final int SWITCH_ON;
    public int dialogType;
    public String enterFrom;
    public String identifier;
    public boolean isChecked;
    public boolean isOutClick;
    public Map<String, String> logMap;
    public View mCheckBoxContainer;
    public View mCheckBoxView;
    public TextView mCopiedLinkTv;
    public View mDismissView;
    public TextView mPrivacySettingTv;
    public RecyclerView mRecyclerView;
    public TextView mTitleTv;
    public int schemaType;
    public boolean showUserPrivacy;
    public String titleText;
    public final String KEY_CAN_BE_FOUND_BY_SHARE = "hide_reflow";
    public final int SWITCH_OFF = 1;
    public final C1433005cT mAdapter = new C1433005cT();
    public String copiedLinkString = "";
    public final int commonPadding = (int) UIUtils.dip2Px(8.0f);
    public final int paddingStart = (int) UIUtils.dip2Px(10.0f);

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/share/socialpanel/dialog/LinkShareToThirdDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LinkShareToThirdDialogFragment";
    }

    private final boolean dialogStyleSimplify() {
        if (this.dialogType == DialogType.DEFAULT.getType()) {
            return true;
        }
        return false;
    }

    public final void reCopyLink() {
        UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
        if (!UGClipboardUtils.LJ(uGClipboardUtils)) {
            String str = this.copiedLinkString;
            ClipData clipDataNewPlainText = ClipData.newPlainText(str, str);
            Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
            UGClipboardUtils.LIZJ(uGClipboardUtils, clipDataNewPlainText, null, 6);
            ShareProxyService.extService().markLocalCommand(AppContextManager.INSTANCE.getApplicationContext(), this.copiedLinkString);
        }
    }

    public final void toastCopyLinkSuccess() {
        if (dialogStyleSimplify()) {
            ToastOpt.LJ(R.string.__res_0x7f118b19, AFLambdaS417S0000000_4.get$arr$(109), AppContextManager.INSTANCE.getApplicationContext());
        } else {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), C817760Vvn.LJFF(R.string.__res_0x7f118b19), null, null, 0, false, null, false, 252, null);
        }
    }

    public LinkShareToThirdDialogFragment() {
        boolean z;
        if (C0W1N.LIZIZ.LIZ(this.SWITCH_ON, "key_can_be_searched_by_share") == this.SWITCH_ON) {
            z = true;
        } else {
            z = false;
        }
        this.isChecked = z;
        this.enterFrom = "";
        this.identifier = "";
        this.schemaType = 1;
        this.showUserPrivacy = true;
        this.dialogType = DialogType.DEFAULT.getType();
        this.isOutClick = true;
    }

    private final void checkShouldChangeSettingStatus() {
        boolean z;
        int i;
        if (C0W1N.LIZIZ.LIZ(this.SWITCH_ON, "key_can_be_searched_by_share") == this.SWITCH_ON) {
            z = true;
        } else {
            z = false;
        }
        if (z == this.isChecked) {
            return;
        }
        InterfaceC821760W5j interfaceC821760W5jLJIIJJI = AnonymousClass1164.LIZIZ.LJIIJJI();
        String str = this.KEY_CAN_BE_FOUND_BY_SHARE;
        if (this.isChecked) {
            i = this.SWITCH_ON;
        } else {
            i = this.SWITCH_OFF;
        }
        interfaceC821760W5jLJIIJJI.LJIIL(i, str).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 481), 97), new AConsumerS129S0100000_42((Function1) AFLambdaS383S0000000_25.get$arr$(530), 97));
    }

    private final List<OutSideModel> buildThirdShareData() {
        CopyChannelModel copyChannelModel = new CopyChannelModel();
        if (!ABManager.getInstance().getBooleanValue(true, "im_share_copy_panel_enable_copy_link_btn", 31744, true)) {
            copyChannelModel = null;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new OutSideModel[]{new CommentWeChatChannelModel(), new CommentWechatMomentChannelModel(), new CommentQQChannelModel(), new CommentQZoneChannelModel(), new CommentWeiboChannelModel()});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((AbstractC1069140dor) obj).LJI()) {
                arrayList.add(obj);
            }
        }
        List<AbstractC1069140dor> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (dialogStyleSimplify()) {
            if (mutableList.isEmpty() && copyChannelModel != null) {
                mutableList.add(copyChannelModel);
            }
        } else if (copyChannelModel != null) {
            mutableList.add(copyChannelModel);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) ShareCopySortSettings.LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            for (AbstractC1069140dor abstractC1069140dor : mutableList) {
                if (Intrinsics.areEqual(abstractC1069140dor.LJIIJ().getValue(), next)) {
                    arrayList2.add(abstractC1069140dor);
                }
            }
        }
        return arrayList2;
    }

    private final void initParam() throws JSONException {
        String string;
        String string2;
        int i;
        boolean z;
        String string3;
        String string4;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString(KEY_COPIED_LINK)) == null) {
            string = "";
        }
        this.copiedLinkString = string;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("enter_from")) == null) {
            string2 = "";
        }
        this.enterFrom = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string4 = arguments3.getString("key_identifier")) != null) {
            str = string4;
        }
        this.identifier = str;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            i = arguments4.getInt("schema_type");
        } else {
            i = 1;
        }
        this.schemaType = i;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            z = arguments5.getBoolean("enable_privacy_user_setting");
        } else {
            z = true;
        }
        this.showUserPrivacy = z;
        Bundle arguments6 = getArguments();
        Map<String, String> mapLIZIZ = null;
        if (arguments6 != null) {
            string3 = arguments6.getString("title_text");
        } else {
            string3 = null;
        }
        this.titleText = string3;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            mapLIZIZ = C1837340xnt.LIZIZ(arguments7, "log_map");
        }
        this.logMap = mapLIZIZ;
        if (this.copiedLinkString.length() == 0) {
            dismissAllowingStateLoss();
        }
        C1093850eSi.LIZJ(this.schemaType, "link_share", this.enterFrom);
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.mRecyclerView;
        ViewGroup.LayoutParams layoutParams = null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.mAdapter);
        }
        this.mAdapter.b = new ALambdaS926S0100000_42(this, 482);
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0WRr
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int i;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view) == 0) {
                        i = this.a.paddingStart;
                    } else {
                        i = this.a.commonPadding;
                    }
                    outRect.set(i, 0, 0, 0);
                }
            });
        }
        final List<OutSideModel> listBuildThirdShareData = buildThirdShareData();
        if (!listBuildThirdShareData.isEmpty()) {
            C1433005cT c1433005cT = this.mAdapter;
            c1433005cT.getClass();
            c1433005cT.a = new ArrayList<>(listBuildThirdShareData);
            this.mAdapter.notifyDataSetChanged();
        } else {
            RecyclerView recyclerView4 = this.mRecyclerView;
            if (recyclerView4 != null) {
                UtilityKotlinExtentionsKt.setVisibilityGone(recyclerView4);
            }
            View view = this.mCheckBoxContainer;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) UIUtils.dip2Px(22.0f);
                View view2 = this.mCheckBoxContainer;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                }
            }
        }
        RecyclerView recyclerView5 = this.mRecyclerView;
        if (recyclerView5 != null) {
            TimonTransmit.android_view_View_post(recyclerView5, new Runnable() { // from class: X.15q9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    LinearLayoutManager linearLayoutManager;
                    List<OutSideModel> listEmptyList;
                    if (listBuildThirdShareData.isEmpty()) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        RecyclerView recyclerView6 = this.mRecyclerView;
                        RecyclerView.LayoutManager layoutManager = null;
                        if (recyclerView6 != null) {
                            layoutManager = recyclerView6.getLayoutManager();
                        }
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                            if (iFindFirstVisibleItemPosition >= 0 && iFindFirstVisibleItemPosition < listBuildThirdShareData.size() && iFindLastVisibleItemPosition >= iFindFirstVisibleItemPosition && iFindLastVisibleItemPosition < listBuildThirdShareData.size()) {
                                listEmptyList = listBuildThirdShareData.subList(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition + 1);
                            } else {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                        } else {
                            return;
                        }
                    }
                    if (!listEmptyList.isEmpty()) {
                        LinkShareToThirdDialogFragment linkShareToThirdDialogFragment = this;
                        int i = 0;
                        for (Object obj : listEmptyList) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            OutSideModel outSideModel = (OutSideModel) obj;
                            C1093850eSi.LIZIZ(linkShareToThirdDialogFragment.schemaType, "link_share", linkShareToThirdDialogFragment.enterFrom, outSideModel.j.key());
                            C20685515qE.LIZIZ(Integer.valueOf(linkShareToThirdDialogFragment.schemaType), linkShareToThirdDialogFragment.enterFrom, "show", outSideModel.j.key(), Integer.valueOf(i2), null, null, linkShareToThirdDialogFragment.logMap, 96);
                            i = i2;
                        }
                        return;
                    }
                    Integer numValueOf = Integer.valueOf(this.schemaType);
                    LinkShareToThirdDialogFragment linkShareToThirdDialogFragment2 = this;
                    C20685515qE.LIZIZ(numValueOf, linkShareToThirdDialogFragment2.enterFrom, "show", null, null, null, null, linkShareToThirdDialogFragment2.logMap, 120);
                }
            });
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(requireContext(), R.style.__res_0x7f120936) { // from class: com.ss.android.ugc.aweme.share.socialpanel.dialog.LinkShareToThirdDialogFragment.onCreateDialog.1
            @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
            public void onCreate(Bundle bundle2) {
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
                Window window = getWindow();
                if (window != null) {
                    int screenHeight = com.bytedance.common.utility.UIUtils.getScreenHeight(window.getContext()) - com.bytedance.common.utility.UIUtils.getStatusBarHeight(window.getContext());
                    if (screenHeight == 0) {
                        screenHeight = -1;
                    }
                    window.setLayout(-1, screenHeight);
                    window.setGravity(80);
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    window.getAttributes().gravity = 80;
                    window.setAttributes(attributes);
                    viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
                    if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundDrawable(new ColorDrawable(0));
                    }
                    setCanceledOnTouchOutside(true);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = null;
                }
                BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById).setPeekHeight(com.bytedance.common.utility.UIUtils.getScreenHeight(getContext()));
            }
        };
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int type;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            type = arguments.getInt("dialog_type");
        } else {
            type = DialogType.DEFAULT.getType();
        }
        this.dialogType = type;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String str;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.isOutClick) {
            str = "other_close";
        } else {
            str = "close";
        }
        C1093850eSi.LIZ(this.schemaType, "link_share", this.enterFrom, str);
        checkShouldChangeSettingStatus();
    }

    private final String getPlatform(OutSideModel outSideModel) {
        if (outSideModel instanceof CopyChannelModel) {
            return "share_link";
        }
        if (outSideModel instanceof CommentWeChatChannelModel) {
            return "weixin";
        }
        if (outSideModel instanceof CommentWechatMomentChannelModel) {
            return "weixin_moment";
        }
        if (outSideModel instanceof CommentQQChannelModel) {
            return "qq";
        }
        if (outSideModel instanceof CommentQZoneChannelModel) {
            return "qzone";
        }
        if (outSideModel instanceof CommentWeiboChannelModel) {
            return "weibo";
        }
        return "";
    }

    private final HashMap<String, Object> getShareParams(OutSideModel outSideModel) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("schema_type", Integer.valueOf(this.schemaType));
        map.put("object_id", this.identifier);
        map.put("enter_from", this.enterFrom);
        map.put("share_channel", outSideModel.LJIIJ().getValue());
        map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
        return map;
    }

    private final void imEvent(OutSideModel outSideModel) {
        String str;
        String str2;
        Map<String, String> map = this.logMap;
        if (map != null && (str = map.get("conversation_id")) != null) {
            String enterFrom = this.enterFrom;
            Map<String, String> map2 = this.logMap;
            if (map2 == null || (str2 = map2.get("enter_method")) == null) {
                str2 = "";
            }
            String platform = getPlatform(outSideModel);
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(platform, "platform");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("conversation_id", str);
            linkedHashMap.put("enter_from", enterFrom);
            linkedHashMap.put("enter_method", str2);
            linkedHashMap.put("platform", platform);
            C1866710yZG.LJFF("im_group_friend_share_click", linkedHashMap);
        }
    }

    private final void initView(View view) throws JSONException {
        TextView textView;
        this.mCopiedLinkTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x6l);
        this.mTitleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x6p);
        this.mPrivacySettingTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x6m);
        if (ABManager.getInstance().getBooleanValue(true, "im_share_copy_panel_enable_copy_link_btn", 31744, true)) {
            TextView textView2 = this.mTitleTv;
            if (textView2 != null) {
                textView2.setText(((C959250axc) IMShareCopyPanelTextConfig.LIZIZ.getValue()).LIZ());
            }
            TextView textView3 = this.mPrivacySettingTv;
            if (textView3 != null) {
                textView3.setText(((C959250axc) IMShareCopyPanelTextConfig.LIZIZ.getValue()).LIZIZ());
            }
        }
        String str = this.titleText;
        if (str != null && (textView = this.mTitleTv) != null) {
            textView.setText(str);
        }
        this.mRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x6n);
        this.mDismissView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x6k);
        this.mCheckBoxView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x6j);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x6t);
        this.mCheckBoxContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!this.showUserPrivacy) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.setPadding(0, UnitUtils.dp2px(24.0d), 0, 0);
            }
        }
        TextView textView4 = this.mCopiedLinkTv;
        if (textView4 != null) {
            textView4.setText(this.copiedLinkString);
        }
        TextView textView5 = this.mCopiedLinkTv;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS33S0200000_20(this, textView5, 81));
        }
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0WEf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.toastCopyLinkSuccess();
                }
            });
        }
        C1093850eSi.LIZIZ(this.schemaType, "link_share", this.enterFrom, "close");
        C1093850eSi.LIZIZ(this.schemaType, "link_share", this.enterFrom, "copy");
        View view2 = this.mDismissView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, this, 1038));
        }
        View view3 = this.mCheckBoxContainer;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS57S0100000_20(this, 163));
        }
        View view4 = this.mCheckBoxView;
        if (view4 != null) {
            view4.setSelected(this.isChecked);
        }
        initRecyclerView();
    }

    public final void gotoOtherApp(OutSideModel outSideModel) {
        if (getContext() == null) {
            return;
        }
        reCopyLink();
        imEvent(outSideModel);
        if (outSideModel instanceof CopyChannelModel) {
            if (dialogStyleSimplify()) {
                ToastOpt.LJ(R.string.__res_0x7f118b19, AFLambdaS414S0000000_1.get$arr$(105), AppContextManager.INSTANCE.getApplicationContext());
                return;
            } else {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), C817760Vvn.LJFF(R.string.__res_0x7f118b19), null, null, 0, false, null, false, 252, null);
                return;
            }
        }
        InterfaceC1147480frD shareItem = ShareManager.inst().getShareItem(outSideModel.LJIIJ().getValue());
        HashMap<String, Object> shareParams = getShareParams(outSideModel);
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : shareParams.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_after_link", jSONObject, "com.ss.android.ugc.aweme.shareplatform.monitor.ShareTeaMobHelper", "com.ss.android.ugc.aweme.shareplatform.monitor.ShareTeaMobHelper", "afterShare", "(Ljava/util/Map;)V", "0");
        ShareAppJumpUtils.LIZ(shareItem, getContext(), C20657915lm.LIZ(), true);
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initParam();
        initView(view);
    }

    public final void showAllowingStateLoss(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            Field declaredField = DialogFragment.class.getDeclaredField("mDismissed");
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            declaredField.set(this, Boolean.FALSE);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.soc5.di.lin3", "sall1sta1los", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sha.soc5.di.lin3", "sall1sta1los", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        try {
            Field declaredField2 = DialogFragment.class.getDeclaredField("mShownByMe");
            Intrinsics.checkNotNullExpressionValue(declaredField2, "getDeclaredField(...)");
            declaredField2.setAccessible(true);
            declaredField2.set(this, Boolean.TRUE);
        } catch (IllegalAccessException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sha.soc5.di.lin3", "sall1sta1los", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        } catch (NoSuchFieldException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sha.soc5.di.lin3", "sall1sta1los", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (dialogStyleSimplify()) {
            i = R.layout.__res_0x7f0d33e1;
        } else {
            i = R.layout.__res_0x7f0d33e0;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }
}
