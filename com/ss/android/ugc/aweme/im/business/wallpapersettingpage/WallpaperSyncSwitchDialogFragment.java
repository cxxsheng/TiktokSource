package com.ss.android.ugc.aweme.im.business.wallpapersettingpage;

import X.C1435805cv;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1847060y3Z;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C549790LaY;
import X.InterfaceC398260Fcj;
import X.InterfaceC559030LpS;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.SwitchCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WallpaperSyncSwitchDialogFragment extends ImHintDialogFragment implements InterfaceC398260Fcj {
    public static final C549790LaY Companion = new Object() { // from class: X.0LaY
    };
    public final /* synthetic */ C1847060y3Z $$delegate_0 = new C1847060y3Z(0);
    public boolean autoSyncValue;
    public Function1<? super Boolean, Unit> changeAction;
    public String conversationId;
    public SwitchCompat syncSwitch;

    @Override // X.InterfaceC398260Fcj
    public int getDp(int i) {
        return this.$$delegate_0.getDp(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/wallpapersettingpage/WallpaperSyncSwitchDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WallpaperSyncSwitchDialogFragment";
    }

    public <T> T hookLayoutInflater(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return (T) this.$$delegate_0.LIZ(block);
    }

    public final boolean getAutoSyncValue() {
        return this.autoSyncValue;
    }

    public final Function1<Boolean, Unit> getChangeAction() {
        return this.changeAction;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final SwitchCompat getSyncSwitch() {
        return this.syncSwitch;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        mobResult();
    }

    public final void mobResult() {
        String str;
        String str2;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII != null) {
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (this.autoSyncValue) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("switch", str);
            if (conversationLJII.isGroupChat()) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            c1849320y7D.LJJIFFI("chat_type", str2);
            if (conversationLJII.isGroupChat()) {
                String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversationLJII);
                if (strLJJIJIIJIL == null) {
                    strLJJIJIIJIL = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                c1849320y7D.LJJIFFI("group_type", strLJJIJIIJIL);
            }
            C1866710yZG.LJFF("click_autosyn_chat_background_alert_confirm", c1849320y7D.builder());
        }
    }

    public final void setAutoSyncValue(boolean z) {
        this.autoSyncValue = z;
    }

    public final void setChangeAction(Function1<? super Boolean, Unit> function1) {
        this.changeAction = function1;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setSyncSwitch(SwitchCompat switchCompat) {
        this.syncSwitch = switchCompat;
    }

    public final void submitChange(boolean z) {
        Function1<? super Boolean, Unit> function1 = this.changeAction;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        this.autoSyncValue = z;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("conversation_id")) != null) {
            this.conversationId = string;
        }
        if (this.conversationId == null) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        Object objHookLayoutInflater = hookLayoutInflater(new ALambdaS538S0200000_13(this, bundle, 34));
        Intrinsics.checkNotNullExpressionValue(objHookLayoutInflater, "hookLayoutInflater(...)");
        return (LayoutInflater) objHookLayoutInflater;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String string;
        Resources resources;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setSkipCollapsed(true);
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII == null) {
            dismissAllowingStateLoss();
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2543));
            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            if (context != null && (resources = context.getResources()) != null) {
                string = resources.getString(R.string.__res_0x7f113d12);
            } else {
                string = null;
            }
            C1435805cv.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, string);
        }
        SwitchCompat switchCompat = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zrq);
        this.syncSwitch = switchCompat;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zsq);
        switchCompat.setTrackTintList(AppCompatResources.getColorStateList(C1740710vI2.LIZJ(), R.color.__res_0x7f0607eb));
        switchCompat.setThumbTintList(AppCompatResources.getColorStateList(C1740710vI2.LIZJ(), R.color.__res_0x7f0607e9));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3c3_res_0x7f0abed3);
        if (textView != null) {
            textView.setText(R.string.__res_0x7f114cf8);
        }
        boolean zLLLIIIL = ConversationExtKt.LLLIIIL(conversationLJII);
        this.autoSyncValue = zLLLIIIL;
        switchCompat.setChecked(zLLLIIIL);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(switchCompat, 2542));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(switchCompat, new CompoundButton.OnCheckedChangeListener() { // from class: X.0LgV
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.submitChange(z);
            }
        });
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f114cfd);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        if (textView3 != null) {
            textView3.setText(getString(R.string.__res_0x7f114cf6));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d17bc, viewGroup, false);
    }
}
