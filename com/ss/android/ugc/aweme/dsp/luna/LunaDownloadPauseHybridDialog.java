package com.ss.android.ugc.aweme.dsp.luna;

import X.C12Y6;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class LunaDownloadPauseHybridDialog extends LunaDownloadPauseBaseDialog {
    public static final C12Y6 Companion = new Object() { // from class: X.12Y6
    };
    public String messageCache;
    public String titleCache;
    public TextView tvTitle;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ClickType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ClickType[] $VALUES;
        public static final ClickType Cancel;
        public static final ClickType Continue;
        public static final ClickType DownloadManager;
        public static final ClickType Pause;
        public final String logValue;

        public static EnumEntries<ClickType> getEntries() {
            return $ENTRIES;
        }

        public final String getLogValue() {
            return this.logValue;
        }

        public static ClickType[] values() {
            return (ClickType[]) $VALUES.clone();
        }

        static {
            ClickType clickType = new ClickType("DownloadManager", 0, "download_manager");
            DownloadManager = clickType;
            ClickType clickType2 = new ClickType("Continue", 1, "continue");
            Continue = clickType2;
            ClickType clickType3 = new ClickType("Pause", 2, "pause");
            Pause = clickType3;
            ClickType clickType4 = new ClickType("Cancel", 3, "cancel");
            Cancel = clickType4;
            ClickType[] clickTypeArr = {clickType, clickType2, clickType3, clickType4};
            $VALUES = clickTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(clickTypeArr);
        }

        public static ClickType valueOf(String str) {
            return (ClickType) Enum.valueOf(ClickType.class, str);
        }

        public ClickType(String str, int i, String str2) {
            this.logValue = str2;
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.LunaDownloadPauseBaseDialog
    public void onCancel() throws JSONException {
        sendHybridEvent(ClickType.Cancel.getLogValue());
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.LunaDownloadPauseBaseDialog
    public void onContinueClick() throws JSONException {
        sendHybridEvent(ClickType.Continue.getLogValue());
        dismiss();
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.LunaDownloadPauseBaseDialog
    public void onDownloadManagerClick() throws JSONException {
        sendHybridEvent(ClickType.DownloadManager.getLogValue());
        dismiss();
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.LunaDownloadPauseBaseDialog
    public void onPauseClick() throws JSONException {
        sendHybridEvent(ClickType.Pause.getLogValue());
        dismiss();
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.checkNotNullExpressionValue(bundleOnSaveInstanceState, "onSaveInstanceState(...)");
        String str = this.titleCache;
        if (str != null) {
            bundleOnSaveInstanceState.putString("md_luna_download_pause_dialog_title", str);
        }
        String str2 = this.messageCache;
        if (str2 != null) {
            bundleOnSaveInstanceState.putString("md_luna_download_pause_dialog_message", str2);
        }
        return bundleOnSaveInstanceState;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.LunaDownloadPauseBaseDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView(bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LunaDownloadPauseHybridDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void sendHybridEvent(String str) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("click_type", str);
        EventCenter.enqueueEvent(new Event("dsp.onDownloadPauseDialogClick", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    private final void initView(Bundle bundle) {
        if (bundle != null) {
            this.titleCache = bundle.getString("md_luna_download_pause_dialog_title");
            this.messageCache = bundle.getString("md_luna_download_pause_dialog_message");
        }
        TextView textView = (TextView) findViewById(R.id._2nb_res_0x7f0aba26);
        this.tvTitle = textView;
        String str = this.titleCache;
        if (str != null && textView != null) {
            textView.setText(str);
        }
        String str2 = this.messageCache;
        if (str2 != null) {
            TextView tvMessage = getTvMessage();
            if (tvMessage != null) {
                tvMessage.setText(str2);
            }
            TextView tvMessage2 = getTvMessage();
            if (tvMessage2 != null) {
                tvMessage2.setVisibility(0);
                return;
            }
            return;
        }
        TextView tvMessage3 = getTvMessage();
        if (tvMessage3 == null) {
            return;
        }
        tvMessage3.setVisibility(8);
    }

    public final void show(String str, String str2) {
        this.titleCache = str;
        this.messageCache = str2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
    }
}
