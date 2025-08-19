package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs;

import X.C1866710yZG;
import X.C20542815Jv;
import X.InterfaceC20542515Js;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog2;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.BaseDialogPanel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class ImBaseSecuritySkyEyeDialog2 extends ImBaseSecuritySkyEyeDialog {
    public static final C20542815Jv Companion = new Object() { // from class: X.15Jv
    };
    public final String audioPath;
    public ImSecurityInterventionConfig config;
    public final long conversationId;
    public final boolean isGroupChat;
    public final int lastDialogId;
    public int level;
    public final InterfaceC20542515Js mPanelHost;
    public BaseDialogPanel panel;

    public abstract BaseDialogPanel onCreatePanel(View view);

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final long getConversationId() {
        return this.conversationId;
    }

    public final int getLevel() {
        return this.level;
    }

    public final InterfaceC20542515Js getMPanelHost() {
        return this.mPanelHost;
    }

    public final boolean isGroupChat() {
        return this.isGroupChat;
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog
    public void mobActivityFinish() {
        super.mobActivityFinish();
        BaseDialogPanel baseDialogPanel = this.panel;
        if (baseDialogPanel != null) {
            baseDialogPanel.LJII();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        BaseDialogPanel baseDialogPanel = this.panel;
        if (baseDialogPanel != null) {
            baseDialogPanel.LJIIIZ();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        BaseDialogPanel baseDialogPanel = this.panel;
        if (baseDialogPanel != null) {
            baseDialogPanel.LJIIIZ();
        }
    }

    public final int getConfigId() {
        Integer numLJI;
        ImSecurityInterventionConfig imSecurityInterventionConfig = this.config;
        if (imSecurityInterventionConfig != null && (numLJI = imSecurityInterventionConfig.LJI()) != null) {
            return numLJI.intValue();
        }
        return -1;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        ImSecurityInterventionConfig imSecurityInterventionConfig = this.config;
        if (imSecurityInterventionConfig != null) {
            outState.putParcelable("config", imSecurityInterventionConfig);
        }
        outState.putInt("level", this.level);
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        ImSecurityInterventionConfig imSecurityInterventionConfig;
        int i;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if ((bundle == null || (imSecurityInterventionConfig = (ImSecurityInterventionConfig) bundle.getParcelable("config")) == null) && (imSecurityInterventionConfig = this.config) == null) {
            dismiss();
            return;
        }
        this.config = imSecurityInterventionConfig;
        if (bundle != null) {
            i = bundle.getInt("level", this.level);
        } else {
            i = this.level;
        }
        this.level = i;
        BaseDialogPanel baseDialogPanelOnCreatePanel = onCreatePanel(view);
        int i2 = this.level;
        long j = this.conversationId;
        boolean z = this.isGroupChat;
        String str2 = this.audioPath;
        baseDialogPanelOnCreatePanel.getClass();
        baseDialogPanelOnCreatePanel.LIZIZ = imSecurityInterventionConfig;
        baseDialogPanelOnCreatePanel.LIZJ = i2;
        baseDialogPanelOnCreatePanel.LIZLLL = j;
        baseDialogPanelOnCreatePanel.LJ = z;
        baseDialogPanelOnCreatePanel.LJFF = str2;
        baseDialogPanelOnCreatePanel.LJIIIIZZ(imSecurityInterventionConfig);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("toast_id", baseDialogPanelOnCreatePanel.LIZ());
        jSONObject.put("window_type", baseDialogPanelOnCreatePanel.LJ());
        if (z) {
            str = "group";
        } else {
            str = "private";
        }
        jSONObject.put("chat_type", str);
        jSONObject.put("conversation_id", j);
        jSONObject.put("action_type", "show");
        jSONObject.put("skyeye_extra", baseDialogPanelOnCreatePanel.LIZLLL());
        C1866710yZG.LJI("im_warning_window", jSONObject);
        this.panel = baseDialogPanelOnCreatePanel;
    }

    public ImBaseSecuritySkyEyeDialog2(int i, int i2, ImSecurityInterventionConfig imSecurityInterventionConfig, final Bundle bundle) {
        String string;
        this.level = i;
        this.lastDialogId = i2;
        this.config = imSecurityInterventionConfig;
        this.isGroupChat = bundle != null ? bundle.getBoolean("sky_eye_info_is_group", false) : false;
        this.conversationId = bundle != null ? bundle.getLong("conversation_id_key", 0L) : 0L;
        if (bundle != null) {
            string = bundle.getString("sky_eye_audio_path_key");
        } else {
            string = null;
        }
        this.audioPath = string;
        setStyle(1, R.style.__res_0x7f12089a);
        this.mPanelHost = new InterfaceC20542515Js() { // from class: X.15Ju
            @Override // X.InterfaceC20542515Js
            public final LifecycleCoroutineScope LLJIJIL() {
                return LifecycleOwnerKt.getLifecycleScope(this.LIZ);
            }

            @Override // X.InterfaceC20542515Js
            public final boolean LLJILJIL() {
                return this.LIZ.isAdded();
            }

            @Override // X.InterfaceC20542515Js
            public final String getExtra() {
                Bundle bundle2 = bundle;
                if (bundle2 != null) {
                    return bundle2.getString("sky_eye_extra");
                }
                return null;
            }

            @Override // X.InterfaceC20542515Js
            public final void LLJILJILJ(int i3) {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null) {
                    return;
                }
                ImBaseSecuritySkyEyeDialog2 imBaseSecuritySkyEyeDialog2 = this.LIZ;
                imBaseSecuritySkyEyeDialog2.goNextDialog(activity, imBaseSecuritySkyEyeDialog2.getConfigId(), i3);
            }

            @Override // X.InterfaceC20542515Js
            public final void LLJILLL(int i3, C1098060eZV result) {
                Intrinsics.checkNotNullParameter(result, "result");
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null) {
                    return;
                }
                this.LIZ.addActionsPath(activity, i3, result);
            }
        };
    }
}
