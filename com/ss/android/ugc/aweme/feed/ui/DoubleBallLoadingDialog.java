package com.ss.android.ugc.aweme.feed.ui;

import X.C1345480l0Z;
import X.C1345490l0a;
import X.InterfaceC1655406Tl;
import Y.ACListenerS41S0100000_3;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class DoubleBallLoadingDialog extends ProgressDialog implements DialogInterface.OnKeyListener {
    public static final C1345490l0a Companion = new C1345490l0a();
    public InterfaceC1655406Tl cancelListener;
    public final CancelType cancelType;
    public ImageView mCancelView;
    public boolean mCreated;
    public DmtStatusView mDmtStatusView;
    public CharSequence mMessage;
    public int mProgressIntValue;
    public TextView mProgressTextView;
    public ViewGroup mRootView;
    public Integer progressTextId;

    @JvmStatic
    public static final DoubleBallLoadingDialog initLoadingDialog(Context context, DoubleBallLoadingDialog doubleBallLoadingDialog, boolean z) {
        Companion.getClass();
        C1345490l0a.LIZ(context, doubleBallLoadingDialog, z);
        return doubleBallLoadingDialog;
    }

    @JvmStatic
    public static final DoubleBallLoadingDialog show(Context context, CancelType cancelType, InterfaceC1655406Tl interfaceC1655406Tl) {
        Companion.getClass();
        return C1345490l0a.LIZIZ(context, cancelType, interfaceC1655406Tl);
    }

    @JvmStatic
    public static final DoubleBallLoadingDialog showOrCreate(Context context, CancelType cancelType, InterfaceC1655406Tl interfaceC1655406Tl, boolean z) {
        Companion.getClass();
        return C1345490l0a.LIZJ(context, cancelType, interfaceC1655406Tl, z);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    public final InterfaceC1655406Tl getCancelListener() {
        return this.cancelListener;
    }

    public final Integer getProgressTextId() {
        return this.progressTextId;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CancelType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CancelType[] $VALUES;
        public static final CancelType GONE;
        public static final CancelType VISIBLE;
        public static final CancelType VISIBLE_AFTER_5S;

        public static EnumEntries<CancelType> getEntries() {
            return $ENTRIES;
        }

        public static CancelType[] values() {
            return (CancelType[]) $VALUES.clone();
        }

        static {
            CancelType cancelType = new CancelType("GONE", 0);
            GONE = cancelType;
            CancelType cancelType2 = new CancelType("VISIBLE", 1);
            VISIBLE = cancelType2;
            CancelType cancelType3 = new CancelType("VISIBLE_AFTER_5S", 2);
            VISIBLE_AFTER_5S = cancelType3;
            CancelType[] cancelTypeArr = {cancelType, cancelType2, cancelType3};
            $VALUES = cancelTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cancelTypeArr);
        }

        public static CancelType valueOf(String str) {
            return (CancelType) Enum.valueOf(CancelType.class, str);
        }

        public CancelType(String str, int i) {
        }
    }

    public final void setBackgroundEmpty() {
        ViewGroup viewGroup = this.mRootView;
        if (viewGroup != null) {
            viewGroup.setBackground(null);
        }
    }

    public final void setNoMessage() {
        TextView textView = this.mProgressTextView;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private final void initData() {
        this.mCreated = true;
        setProgress(this.mProgressIntValue);
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
            builder.useDefaultLoadingView();
            dmtStatusView.setBuilder(builder);
        }
        DmtStatusView dmtStatusView2 = this.mDmtStatusView;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
        setCanceledOnTouchOutside(false);
        ImageView imageView = this.mCancelView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS41S0100000_3(this, 328));
        }
    }

    private final void initView() {
        this.mRootView = (ViewGroup) findViewById(R.id.root);
        this.mCancelView = (ImageView) findViewById(R.id.c1q);
        this.mProgressTextView = (TextView) findViewById(R.id.e8);
        this.mDmtStatusView = (DmtStatusView) findViewById(R.id.uje);
        initCancelView();
    }

    public final void initCancelView() {
        int i = C1345480l0Z.LIZ[this.cancelType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ViewGroup viewGroup = this.mRootView;
                    if (viewGroup != null) {
                        TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0l0c
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ImageView imageView = this.a.mCancelView;
                                if (imageView != null) {
                                    imageView.setVisibility(0);
                                }
                            }
                        }, 5000L);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ImageView imageView = this.mCancelView;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(0);
            return;
        }
        ImageView imageView2 = this.mCancelView;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(8);
    }

    public final void setCancelListener(InterfaceC1655406Tl interfaceC1655406Tl) {
        this.cancelListener = interfaceC1655406Tl;
    }

    public final void setProgressTextId(Integer num) {
        this.progressTextId = num;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DoubleBallLoadingDialog(Context context) {
        this(context, R.style.__res_0x7f1206e3, CancelType.GONE);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d08d4);
        initView();
        initData();
    }

    public final void setProgressTextWidth(int i) {
        TextView textView = this.mProgressTextView;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        }
    }

    @JvmStatic
    public static final DoubleBallLoadingDialog show(Context context) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(context);
        C1345490l0a.LIZ(context, doubleBallLoadingDialog, false);
        return doubleBallLoadingDialog;
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        int i;
        super.setMessage(charSequence);
        if (this.mCreated) {
            TextView textView = this.mProgressTextView;
            if (textView != null) {
                textView.setText(charSequence);
            }
            TextView textView2 = this.mProgressTextView;
            if (textView2 != null) {
                if (TextUtils.isEmpty(charSequence)) {
                    i = 8;
                } else {
                    i = 0;
                }
                textView2.setVisibility(i);
            }
        }
        this.mMessage = charSequence;
    }

    @Override // android.app.ProgressDialog
    public void setProgress(int i) {
        String strRelease;
        if (i < this.mProgressIntValue) {
            return;
        }
        if (this.mCreated) {
            TextView textView = this.mProgressTextView;
            Intrinsics.checkNotNull(textView);
            if (this.progressTextId != null) {
                Context context = getContext();
                Integer num = this.progressTextId;
                Intrinsics.checkNotNull(num);
                strRelease = context.getString(num.intValue(), Integer.valueOf(i));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getContext().getResources().getString(R.string.__res_0x7f11854f));
                sb.append(i);
                sb.append('%');
                strRelease = StringBuilderCache.release(sb);
            }
            textView.setText(strRelease);
        }
        this.mProgressIntValue = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DoubleBallLoadingDialog(Context context, int i) {
        this(context, i, CancelType.GONE);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @JvmStatic
    public static final DoubleBallLoadingDialog show(Context context, int i) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(context, i);
        C1345490l0a.LIZ(context, doubleBallLoadingDialog, false);
        return doubleBallLoadingDialog;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DoubleBallLoadingDialog(Context context, CancelType cancelType) {
        this(context, R.style.__res_0x7f1206e3, cancelType);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleBallLoadingDialog(Context context, int i, CancelType cancelType) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        this.cancelType = cancelType;
    }

    @JvmStatic
    public static final DoubleBallLoadingDialog show(Context context, int i, CancelType cancelType, InterfaceC1655406Tl cancelListener) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        Intrinsics.checkNotNullParameter(cancelListener, "cancelListener");
        DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(context, i, cancelType);
        doubleBallLoadingDialog.setCancelListener(cancelListener);
        C1345490l0a.LIZ(context, doubleBallLoadingDialog, false);
        return doubleBallLoadingDialog;
    }
}
