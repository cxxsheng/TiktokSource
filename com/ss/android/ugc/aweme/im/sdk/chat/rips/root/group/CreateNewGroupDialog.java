package com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group;

import X.C0FQE;
import X.C0G0D;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1834950xk2;
import X.C1834960xk3;
import X.C1865600yXT;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS61S0100000_24;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.CreateNewGroupConfig;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.exview.ImImageView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public class CreateNewGroupDialog extends BottomSheetDialogFragment {
    public static final C1834960xk3 Companion = new Object() { // from class: X.0xk3
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public Conversation createNewConversation;
    public String mAvatarUrl;
    public Conversation mConversation;
    public String mEnterFrom;

    public final Conversation getCreateNewConversation() {
        return this.createNewConversation;
    }

    public final String getMAvatarUrl() {
        return this.mAvatarUrl;
    }

    public final Conversation getMConversation() {
        return this.mConversation;
    }

    public final String getMEnterFrom() {
        return this.mEnterFrom;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public String getDefaultName() {
        return getDefaultGroupName();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void changeAvatar() {
        CreateNewGroupConfig createNewGroupConfig = C1834950xk2.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        CreateNewGroupConfig createNewGroupConfig2 = C1834950xk2.LIZ;
        CreateNewGroupConfig createNewGroupConfig3 = (CreateNewGroupConfig) settingsManager.getValueSafely("create_new_group_avatar", CreateNewGroupConfig.class, createNewGroupConfig2);
        if (createNewGroupConfig3 != null) {
            createNewGroupConfig2 = createNewGroupConfig3;
        }
        List<String> avatars = createNewGroupConfig2.getAvatars();
        Intrinsics.checkNotNull(avatars);
        this.mAvatarUrl = (String) CollectionsKt___CollectionsKt.random(avatars, Random.Default);
        ImFrescoHelper.LIZIZ((SimpleDraweeView) _$_findCachedViewById(R.id.j9e), this.mAvatarUrl, "CreateNewGroupDialog");
    }

    public void initAraguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mConversation = C1723450uqC.LIZ().LJII(arguments.getString("KEY_CONVERSATION_ID"));
            String string = arguments.getString("KEY_ENTER_FROM");
            if (string == null) {
                string = "action_bar";
            }
            this.mEnterFrom = string;
        }
    }

    private final String getDefaultGroupName() {
        String strSubstring;
        String nickname = C0FQE.LIZIZ().getNickname();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nickname);
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140d1));
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease.length() > 20) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140d0);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            if (nickname != null) {
                strSubstring = nickname.substring(0, 20 - string.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            sb2.append(strSubstring);
            sb2.append(string);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public final void setCreateNewConversation(Conversation conversation) {
        this.createNewConversation = conversation;
    }

    public final void setMAvatarUrl(String str) {
        this.mAvatarUrl = str;
    }

    public final void setMConversation(Conversation conversation) {
        this.mConversation = conversation;
    }

    public final void setMEnterFrom(String str) {
        this.mEnterFrom = str;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1208a7);
        initAraguments();
        C1865600yXT.LIZJ(this.mEnterFrom);
    }

    /* loaded from: classes23.dex */
    public final class InnerDialog extends BottomSheetDialog {
        public final /* synthetic */ CreateNewGroupDialog this$0;

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            BottomSheetBehavior bottomSheetBehaviorFrom;
            super.onCreate(bundle);
            setCancelable(true);
            setCanceledOnTouchOutside(true);
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
            }
            UIUtils.dip2Px(getContext(), 0.0f);
            if (viewFindViewById != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
                bottomSheetBehaviorFrom.setState(3);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(CreateNewGroupDialog createNewGroupDialog, Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = createNewGroupDialog;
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        InnerDialog innerDialog = new InnerDialog(this, context, R.style.__res_0x7f1208a5);
        Window window = innerDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        return innerDialog;
    }

    public void fillGroupParams(CreateGroupParams params) {
        Long longOrNull;
        String str;
        String conversationId;
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        String uid = C0FQE.LIZIZ().getUid();
        if (uid != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
        } else {
            longOrNull = null;
        }
        params.addUserIdList(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(C0G0D.LJII(longOrNull))));
        Map<String, String> extParams = params.getExtParams();
        if (_$_findCachedViewById(R.id.checkbox).isSelected()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        extParams.put("a:s_sync_parent_group", str);
        Map<String, String> extParams2 = params.getExtParams();
        Conversation conversation = this.mConversation;
        String str2 = "";
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        extParams2.put("a:s_parent_group_id", conversationId);
        Map<String, String> extParams3 = params.getExtParams();
        Editable text = ((AppCompatEditText) _$_findCachedViewById(R.id.lwi)).getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        extParams3.put("group_name", string);
        Map<String, String> extParams4 = params.getExtParams();
        String str3 = this.mAvatarUrl;
        if (str3 != null) {
            str2 = str3;
        }
        extParams4.put("group_icon", str2);
        params.getExtParams().put("create_source", "10");
        params.setCallbackForInner(new ALambdaS973S0100000_36(this, 22));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String name;
        ConversationCoreInfo coreInfo;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ImImageView imImageView = (ImImageView) _$_findCachedViewById(R.id.checkbox);
        imImageView.setSelected(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView, new ACListenerS40S0100000_2((Object) imImageView, 2669));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.das), new ACListenerS40S0100000_2(this, 2670));
        if (TextUtils.isEmpty(this.mAvatarUrl)) {
            CreateNewGroupConfig createNewGroupConfig = C1834950xk2.LIZ;
            SettingsManager settingsManager = SettingsManager.getInstance();
            CreateNewGroupConfig createNewGroupConfig2 = C1834950xk2.LIZ;
            CreateNewGroupConfig createNewGroupConfig3 = (CreateNewGroupConfig) settingsManager.getValueSafely("create_new_group_avatar", CreateNewGroupConfig.class, createNewGroupConfig2);
            if (createNewGroupConfig3 != null) {
                createNewGroupConfig2 = createNewGroupConfig3;
            }
            List<String> avatars = createNewGroupConfig2.getAvatars();
            Intrinsics.checkNotNull(avatars);
            this.mAvatarUrl = (String) CollectionsKt___CollectionsKt.random(avatars, Random.Default);
        }
        ImFrescoHelper.LIZIZ((SimpleDraweeView) _$_findCachedViewById(R.id.j9e), this.mAvatarUrl, "CreateNewGroupDialog1");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.j9e), new ACListenerS40S0100000_2(this, 2671));
        final DmtEditText dmtEditText = (DmtEditText) _$_findCachedViewById(R.id.lwi);
        String defaultName = getDefaultName();
        dmtEditText.setText(defaultName);
        dmtEditText.setSelection(defaultName.length());
        dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.05Pe
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                CharSequence charSequenceSubSequence;
                String string2;
                if (editable != null && (string = editable.toString()) != null && string.length() > 15) {
                    TextView textView = (TextView) this.a._$_findCachedViewById(R.id.lwi);
                    if (editable != null && (string2 = editable.toString()) != null) {
                        charSequenceSubSequence = string2.subSequence(0, 15);
                    } else {
                        charSequenceSubSequence = null;
                    }
                    textView.setText(charSequenceSubSequence);
                    ((EditText) this.a._$_findCachedViewById(R.id.lwi)).setSelection(15);
                    C1745020vOz.LJIIIIZZ(dmtEditText.getContext(), "最多输入 15 个字符", 0, 12);
                }
            }
        });
        dmtEditText.requestFocus();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.fuo), new ACListenerS40S0100000_2(this, 2672));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c1o), new ACListenerS40S0100000_2(this, 2673));
        TextView textView = (TextView) _$_findCachedViewById(R.id.hint);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("创建后将群同步到 “");
        Conversation conversation = this.mConversation;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
            name = coreInfo.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append((char) 8221);
        textView.setText(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.hint), new ACListenerS40S0100000_2(this, 2674));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ev__res_0x7f0a23e8), new ACListenerS61S0100000_24(this, 93));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d177b, viewGroup, false);
    }
}
