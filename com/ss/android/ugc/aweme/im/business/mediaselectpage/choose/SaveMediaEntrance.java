package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose;

import X.C0M8Q;
import X.InterfaceC1838970xqW;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SaveMediaEntrance extends EnterRelationEntrance {
    public TextView button;
    public final View.OnClickListener clickListener;
    public Status mStatus;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status Failed;
        public static final Status Init;
        public static final Status Loading;
        public static final Status Success;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("Init", 0);
            Init = status;
            Status status2 = new Status("Loading", 1);
            Loading = status2;
            Status status3 = new Status("Success", 2);
            Success = status3;
            Status status4 = new Status("Failed", 3);
            Failed = status4;
            Status[] statusArr = {status, status2, status3, status4};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveMediaEntrance(View.OnClickListener clickListener) {
        super(null, null);
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.clickListener = clickListener;
        this.mStatus = Status.Init;
    }

    public final void setEntranceStatus(Status status) {
        String str;
        Intrinsics.checkNotNullParameter(status, "status");
        this.mStatus = status;
        TextView textView = this.button;
        if (textView != null) {
            int i = C0M8Q.LIZ[status.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        str = "保存";
                    } else {
                        str = "保存失败";
                    }
                } else {
                    str = "保存成功";
                }
            } else {
                str = "保存中";
            }
            textView.setText(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    public View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1c07, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wti);
        }
        this.button = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS42S0100000_4(this, 340));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
