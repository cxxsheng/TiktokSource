package com.ss.android.ugc.aweme.notification.disturb;

import X.C1291504uk;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeOptionsStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class NoticeConfigDialog extends BottomSheetDialog {
    public final Function1<Integer, Unit> callback;
    public final int currentValue;
    public final List<NoticeOptionsStruct> options;

    public final Function1<Integer, Unit> getCallback() {
        return this.callback;
    }

    private final void initData() throws Throwable {
        Object next;
        Iterator<T> it = this.options.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((NoticeOptionsStruct) next).LIZJ() == this.currentValue) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        List<NoticeOptionsStruct> list = this.options;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (NoticeOptionsStruct noticeOptionsStruct : list) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d04f6, (ViewGroup) findViewById(R.id.pnc), false);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title)).setText(noticeOptionsStruct.LIZIZ());
            if (StringExtKt.isNotNullOrEmpty(noticeOptionsStruct.LIZ())) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uvg);
                textView.setVisibility(0);
                textView.setText(noticeOptionsStruct.LIZ());
            }
            if (Intrinsics.areEqual(next, noticeOptionsStruct)) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r0c)).setImageResource(R.drawable.__res_0x7f08093d);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS16S0200000_2(this, noticeOptionsStruct, 835));
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) next2;
            ((ViewGroup) findViewById(R.id.pnc)).addView(view, i, new LinearLayout.LayoutParams(-1, C1291504uk.LIZ(72)));
            if (i != this.options.size()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider).setVisibility(0);
            }
            i = i2;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        int i;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d04f7);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.xww), new ACListenerS40S0100000_2(this, 3255));
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Window window = getWindow();
        if (window != null) {
            if (screenHeight == 0) {
                i = -1;
            } else {
                i = -2;
            }
            window.setLayout(-1, i);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            setCanceledOnTouchOutside(true);
        }
        initData();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NoticeConfigDialog(Context context, int i, List<NoticeOptionsStruct> options, Function1<? super Integer, Unit> callback) {
        super(context, R.style.__res_0x7f120661);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.currentValue = i;
        this.options = options;
        this.callback = callback;
    }
}
