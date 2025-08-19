package com.bytedance.android.livesdk.record.admin;

import X.AnonymousClass0707;
import X.C1870207Eb;
import X.C1870307Ec;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveVideoPreviewView;
import com.bytedance.android.livesdk.message.model.AdminRecordMessage;
import com.bytedance.android.livesdk.record.admin.AdminRecordAnchorPreviewDialog;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.PublishItemTextExtraInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public final class AdminRecordAnchorPreviewDialog extends CommonBottomDialog {
    public int MAX_LENGTH;
    public final String TAG;
    public final AnonymousClass0707 actionListener;
    public final AdminRecordMessage recordMsg;
    public final C1870207Eb tagOperateInputFilter;
    public final C1870307Ec textWatcher;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d390c;
    }

    public final AnonymousClass0707 getActionListener() {
        return this.actionListener;
    }

    public final AdminRecordMessage getRecordMsg() {
        return this.recordMsg;
    }

    private final List<PublishItemTextExtraInfo> getAllTagTextInfos() {
        return this.recordMsg.textDescInfos;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (findViewById(R.id.qbr) != null) {
            Object systemService = getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(findViewById(R.id.qbr).getWindowToken(), 0);
        }
        super.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean richTextOperate(boolean r12) {
        /*
            r11 = this;
            com.bytedance.android.livesdk.message.model.AdminRecordMessage r0 = r11.recordMsg
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.PublishItemTextExtraInfo> r0 = r0.textDescInfos
            boolean r0 = r0.isEmpty()
            r10 = 0
            if (r0 == 0) goto Lc
            return r10
        Lc:
            r1 = 2131389599(0x7f0a6c9f, float:1.8399746E38)
            android.view.View r0 = r11.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            int r9 = r0.getSelectionStart()
            android.view.View r0 = r11.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            int r8 = r0.getSelectionEnd()
            java.util.List r1 = r11.getAllTagTextInfos()
            java.lang.String r0 = "getAllTagTextInfos(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r7 = r1.iterator()
        L30:
            boolean r0 = r7.hasNext()
            r6 = 1
            if (r0 == 0) goto L73
            java.lang.Object r5 = r7.next()
            r4 = r5
            com.bytedance.android.livesdkapi.depend.model.live.PublishItemTextExtraInfo r4 = (com.bytedance.android.livesdkapi.depend.model.live.PublishItemTextExtraInfo) r4
            int r3 = r4.start
            if (r3 < r9) goto L71
            int r0 = r4.stop
            if (r0 > r8) goto L71
            r2 = 1
        L47:
            if (r8 <= r3) goto L6f
            int r0 = r4.stop
            if (r12 == 0) goto L6c
            if (r8 >= r0) goto L6f
        L4f:
            r1 = 1
        L50:
            if (r9 <= r3) goto L6a
            int r0 = r4.stop
            if (r12 == 0) goto L67
            if (r9 >= r0) goto L6a
        L58:
            r0 = 1
        L59:
            if (r2 != 0) goto L5f
            if (r1 != 0) goto L5f
            if (r0 == 0) goto L30
        L5f:
            if (r5 == 0) goto L73
            java.lang.String r0 = "话题及好友信息不支持编辑"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return r6
        L67:
            if (r9 > r0) goto L6a
            goto L58
        L6a:
            r0 = 0
            goto L59
        L6c:
            if (r8 > r0) goto L6f
            goto L4f
        L6f:
            r1 = 0
            goto L50
        L71:
            r2 = 0
            goto L47
        L73:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.record.admin.AdminRecordAnchorPreviewDialog.richTextOperate(boolean):boolean");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.qbq), new ACListenerS41S0100000_3(this, 212));
        LiveVideoPreviewView liveVideoPreviewView = (LiveVideoPreviewView) findViewById(R.id.qbw);
        liveVideoPreviewView.enableSeekBar(true);
        liveVideoPreviewView.enableDrag = true;
        liveVideoPreviewView.cyclePlay = true;
        liveVideoPreviewView.defaultShowTime = true;
        liveVideoPreviewView.setDataSource(this.recordMsg.videoUrl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.qbt), new ACListenerS40S0100000_2(this, 824));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.qbu), new ACListenerS41S0100000_3(this, 213));
        if (this.recordMsg.admin != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(this.recordMsg.admin.name);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("管理员");
            sb2.append(strRelease);
            sb2.append("为你录制了一段精彩片段");
            String strRelease2 = StringBuilderCache.release(sb2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease2);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strRelease2, strRelease, 0, false, 6, (Object) null);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FCDB00")), iIndexOf$default, strRelease.length() + iIndexOf$default, 33);
            ((TextView) findViewById(R.id.qbv)).setText(spannableStringBuilder);
        }
        String str = this.recordMsg.videoText;
        if (str != null && str.length() > 0) {
            String str2 = this.recordMsg.videoText;
            if (str2 == null) {
                str2 = "";
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(this.recordMsg.videoText);
            List<PublishItemTextExtraInfo> allTagTextInfos = getAllTagTextInfos();
            Intrinsics.checkNotNullExpressionValue(allTagTextInfos, "getAllTagTextInfos(...)");
            for (PublishItemTextExtraInfo publishItemTextExtraInfo : allTagTextInfos) {
                if (publishItemTextExtraInfo.start >= 0 && publishItemTextExtraInfo.stop <= str2.length()) {
                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#88FFFFFF")), publishItemTextExtraInfo.start, publishItemTextExtraInfo.stop, 33);
                }
            }
            ((TextView) findViewById(R.id.qbr)).setText(spannableStringBuilder2);
            ((TextView) findViewById(R.id.qbr)).addTextChangedListener(this.textWatcher);
            if (str2.length() > this.MAX_LENGTH) {
                this.MAX_LENGTH = str2.length();
            }
            ((TextView) findViewById(R.id.qbr)).setFilters(new InputFilter[]{this.tagOperateInputFilter, new InputFilter.LengthFilter(this.MAX_LENGTH)});
        }
    }

    public final void updateTagPosWithTextChanged(int i, int i2) {
        List<PublishItemTextExtraInfo> allTagTextInfos = getAllTagTextInfos();
        Intrinsics.checkNotNullExpressionValue(allTagTextInfos, "getAllTagTextInfos(...)");
        for (PublishItemTextExtraInfo publishItemTextExtraInfo : allTagTextInfos) {
            int i3 = publishItemTextExtraInfo.start;
            if (i <= i3) {
                publishItemTextExtraInfo.start = i3 + i2;
                publishItemTextExtraInfo.stop += i2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.07Ec] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.07Eb] */
    public AdminRecordAnchorPreviewDialog(Context context, AdminRecordMessage recordMsg, AnonymousClass0707 actionListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordMsg, "recordMsg");
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.recordMsg = recordMsg;
        this.actionListener = actionListener;
        this.MAX_LENGTH = 55;
        this.TAG = "AdminRecordAnchorPreviewDialog";
        this.textWatcher = new TextWatcher() { // from class: X.07Ec
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.a.updateTagPosWithTextChanged(i, (-i2) + i3);
            }
        };
        this.tagOperateInputFilter = new InputFilter() { // from class: X.07Eb
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                boolean z;
                AdminRecordAnchorPreviewDialog adminRecordAnchorPreviewDialog = this.a;
                if (charSequence != null && charSequence.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (adminRecordAnchorPreviewDialog.richTextOperate(!z)) {
                    if (spanned == null) {
                        return null;
                    }
                    return spanned.subSequence(i3, i4);
                }
                if (charSequence != null && charSequence.length() != 0 && charSequence.length() + ((EditText) this.a.findViewById(R.id.qbr)).getText().length() > this.a.MAX_LENGTH) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("最长可输入");
                    sb.append(this.a.MAX_LENGTH);
                    sb.append("个字符");
                    ToastUtil.centerToast(StringBuilderCache.release(sb));
                }
                return null;
            }
        };
    }
}
