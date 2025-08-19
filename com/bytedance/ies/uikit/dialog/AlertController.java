package com.bytedance.ies.uikit.dialog;

import X.C0XNL;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class AlertController {
    public ListAdapter mAdapter;
    public int mAlertDialogLayout;
    public Button mButtonNegative;
    public Message mButtonNegativeMessage;
    public CharSequence mButtonNegativeText;
    public Button mButtonNeutral;
    public Message mButtonNeutralMessage;
    public CharSequence mButtonNeutralText;
    public int mButtonPanelLayoutHint;
    public int mButtonPanelSideLayout;
    public Button mButtonPositive;
    public Message mButtonPositiveMessage;
    public CharSequence mButtonPositiveText;
    public final Context mContext;
    public View mCustomTitleView;
    public final DialogInterface mDialogInterface;
    public boolean mForceInverseBackground;
    public Handler mHandler;
    public Drawable mIcon;
    public int mIconId;
    public ImageView mIconView;
    public int mListItemLayout;
    public int mListLayout;
    public ListView mListView;
    public CharSequence mMessage;
    public TextView mMessageView;
    public int mMultiChoiceItemLayout;
    public ScrollView mScrollView;
    public int mSingleChoiceItemLayout;
    public CharSequence mTitle;
    public TextView mTitleView;
    public View mView;
    public int mViewLayoutResId;
    public int mViewSpacingBottom;
    public int mViewSpacingLeft;
    public int mViewSpacingRight;
    public boolean mViewSpacingSpecified;
    public int mViewSpacingTop;
    public final Window mWindow;
    public int mCheckedItem = -1;
    public final View.OnClickListener mButtonHandler = new View.OnClickListener() { // from class: com.bytedance.ies.uikit.dialog.AlertController.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            com_bytedance_ies_uikit_dialog_AlertController$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
        }

        public void com_bytedance_ies_uikit_dialog_AlertController$1__onClick$___twin___(View view) {
            Message message;
            Message messageObtain;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.mButtonPositive && (message3 = alertController.mButtonPositiveMessage) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view == alertController.mButtonNegative && (message2 = alertController.mButtonNegativeMessage) != null) {
                messageObtain = Message.obtain(message2);
            } else {
                if (view == alertController.mButtonNeutral && (message = alertController.mButtonNeutralMessage) != null) {
                    messageObtain = Message.obtain(message);
                }
                AlertController alertController2 = AlertController.this;
                alertController2.mHandler.obtainMessage(1, alertController2.mDialogInterface).sendToTarget();
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController22 = AlertController.this;
            alertController22.mHandler.obtainMessage(1, alertController22.mDialogInterface).sendToTarget();
        }

        public static void com_bytedance_ies_uikit_dialog_AlertController$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                com_bytedance_ies_uikit_dialog_AlertController$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
            } else {
                OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                com_bytedance_ies_uikit_dialog_AlertController$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
            }
        }

        public static void com_bytedance_ies_uikit_dialog_AlertController$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
            String simpleName;
            anonymousClass1.com_bytedance_ies_uikit_dialog_AlertController$1__onClick$___twin___(view);
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(anonymousClass1.toString());
                    sb.append(',');
                    if (view == null) {
                        simpleName = null;
                    } else {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.di.AlertController$1", "com_bytedance_ies_uikit_dialog_AlertController$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    };

    public static boolean shouldCenterSingleButton(Context context) {
        return false;
    }

    public ListView getListView() {
        return this.mListView;
    }

    private int selectContentView() {
        int i = this.mButtonPanelSideLayout;
        if (i == 0) {
            return this.mAlertDialogLayout;
        }
        if (this.mButtonPanelLayoutHint == 1) {
            return i;
        }
        return this.mAlertDialogLayout;
    }

    public void installContent() {
        this.mWindow.requestFeature(1);
        this.mWindow.setContentView(selectContentView());
        setupView();
        setupDecor();
    }

    private void setupDecor() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow);
        final View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.eo);
        if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.ies.uikit.dialog.AlertController.2
                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) throws Resources.NotFoundException {
                    if (windowInsets.isRound()) {
                        int dimensionPixelOffset = AlertController.this.mContext.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0700fd);
                        viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
                    }
                    return windowInsets.consumeSystemWindowInsets();
                }
            });
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setFitsSystemWindows(true);
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.requestApplyInsets();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0086 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean setupButtons() {
        /*
            r6 = this;
            android.view.Window r1 = r6.mWindow
            r0 = 2131367597(0x7f0a16ad, float:1.835512E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(r1, r0)
            android.widget.Button r1 = (android.widget.Button) r1
            r6.mButtonPositive = r1
            android.view.View$OnClickListener r0 = r6.mButtonHandler
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
            java.lang.CharSequence r0 = r6.mButtonPositiveText
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r5 = 8
            r2 = 1
            r4 = 0
            if (r0 == 0) goto La6
            android.widget.Button r0 = r6.mButtonPositive
            r0.setVisibility(r5)
            r3 = 0
        L24:
            android.view.Window r1 = r6.mWindow
            r0 = 2131367598(0x7f0a16ae, float:1.8355122E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(r1, r0)
            android.widget.Button r1 = (android.widget.Button) r1
            r6.mButtonNegative = r1
            android.view.View$OnClickListener r0 = r6.mButtonHandler
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
            java.lang.CharSequence r0 = r6.mButtonNegativeText
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L97
            android.widget.Button r0 = r6.mButtonNegative
            r0.setVisibility(r5)
        L43:
            android.view.Window r1 = r6.mWindow
            r0 = 2131367599(0x7f0a16af, float:1.8355124E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(r1, r0)
            android.widget.Button r1 = (android.widget.Button) r1
            r6.mButtonNeutral = r1
            android.view.View$OnClickListener r0 = r6.mButtonHandler
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
            java.lang.CharSequence r0 = r6.mButtonNeutralText
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L88
            android.widget.Button r0 = r6.mButtonNeutral
            r0.setVisibility(r5)
        L62:
            android.content.Context r0 = r6.mContext
            boolean r0 = shouldCenterSingleButton(r0)
            if (r0 == 0) goto L84
            if (r3 != r2) goto L72
            android.widget.Button r0 = r6.mButtonPositive
            r6.centerButton(r0)
        L71:
            return r2
        L72:
            r0 = 2
            if (r3 != r0) goto L7b
            android.widget.Button r0 = r6.mButtonNegative
            r6.centerButton(r0)
            return r2
        L7b:
            r0 = 4
            if (r3 != r0) goto L84
            android.widget.Button r0 = r6.mButtonNeutral
            r6.centerButton(r0)
            return r2
        L84:
            if (r3 != 0) goto L71
            r2 = 0
            return r2
        L88:
            android.widget.Button r1 = r6.mButtonNeutral
            java.lang.CharSequence r0 = r6.mButtonNeutralText
            r1.setText(r0)
            android.widget.Button r0 = r6.mButtonNeutral
            r0.setVisibility(r4)
            r3 = r3 | 4
            goto L62
        L97:
            android.widget.Button r1 = r6.mButtonNegative
            java.lang.CharSequence r0 = r6.mButtonNegativeText
            r1.setText(r0)
            android.widget.Button r0 = r6.mButtonNegative
            r0.setVisibility(r4)
            r3 = r3 | 2
            goto L43
        La6:
            android.widget.Button r1 = r6.mButtonPositive
            java.lang.CharSequence r0 = r6.mButtonPositiveText
            r1.setText(r0)
            android.widget.Button r0 = r6.mButtonPositive
            r0.setVisibility(r4)
            r3 = 1
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.uikit.dialog.AlertController.setupButtons():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007e A[PHI: r3
      0x007e: PHI (r3v1 android.view.View) = (r3v0 android.view.View), (r3v7 android.view.View) binds: [B:12:0x006a, B:16:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6 A[PHI: r3 r14
      0x00d6: PHI (r3v2 android.view.View) = (r3v1 android.view.View), (r3v4 android.view.View) binds: [B:18:0x0083, B:20:0x008c] A[DONT_GENERATE, DONT_INLINE]
      0x00d6: PHI (r14v1 boolean) = (r14v0 boolean), (r14v3 boolean) binds: [B:18:0x0083, B:20:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setupView() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.uikit.dialog.AlertController.setupView():void");
    }

    public void setCustomTitle(View view) {
        this.mCustomTitleView = view;
    }

    public void setInverseBackgroundForced(boolean z) {
        this.mForceInverseBackground = z;
    }

    public void setView(View view) {
        this.mView = view;
        this.mViewLayoutResId = 0;
        this.mViewSpacingSpecified = false;
    }

    /* loaded from: classes45.dex */
    public static final class ButtonHandler extends TransmitHandler {
        public WeakReference<DialogInterface> mDialog;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_bytedance_ies_uikit_dialog_AlertController$ButtonHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public ButtonHandler(DialogInterface dialogInterface) {
            this.mDialog = new WeakReference<>(dialogInterface);
        }

        public void com_bytedance_ies_uikit_dialog_AlertController$ButtonHandler_fork_by_async_handleMessage(Message message) {
            int i = message.what;
            if (i != -3 && i != -2 && i != -1) {
                if (i == 1) {
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
                return;
            }
            ((DialogInterface.OnClickListener) message.obj).onClick(this.mDialog.get(), message.what);
        }
    }

    public void setMessage(CharSequence charSequence) {
        this.mMessage = charSequence;
        TextView textView = this.mMessageView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setView(int i) {
        this.mView = null;
        this.mViewLayoutResId = i;
        this.mViewSpacingSpecified = false;
    }

    public static class AlertParams {
        public ListAdapter mAdapter;
        public boolean[] mCheckedItems;
        public final Context mContext;
        public Cursor mCursor;
        public View mCustomTitleView;
        public boolean mForceInverseBackground;
        public Drawable mIcon;
        public int mIconAttrId;
        public int mIconId;
        public final LayoutInflater mInflater;
        public String mIsCheckedColumn;
        public boolean mIsMultiChoice;
        public boolean mIsSingleChoice;
        public CharSequence[] mItems;
        public String mLabelColumn;
        public CharSequence mMessage;
        public DialogInterface.OnClickListener mNegativeButtonListener;
        public CharSequence mNegativeButtonText;
        public DialogInterface.OnClickListener mNeutralButtonListener;
        public CharSequence mNeutralButtonText;
        public DialogInterface.OnCancelListener mOnCancelListener;
        public DialogInterface.OnMultiChoiceClickListener mOnCheckboxClickListener;
        public DialogInterface.OnClickListener mOnClickListener;
        public DialogInterface.OnDismissListener mOnDismissListener;
        public AdapterView.OnItemSelectedListener mOnItemSelectedListener;
        public DialogInterface.OnKeyListener mOnKeyListener;
        public OnPrepareListViewListener mOnPrepareListViewListener;
        public DialogInterface.OnClickListener mPositiveButtonListener;
        public CharSequence mPositiveButtonText;
        public CharSequence mTitle;
        public View mView;
        public int mViewLayoutResId;
        public int mViewSpacingBottom;
        public int mViewSpacingLeft;
        public int mViewSpacingRight;
        public boolean mViewSpacingSpecified;
        public int mViewSpacingTop;
        public int mCheckedItem = -1;
        public boolean mRecycleOnMeasure = true;
        public boolean mCancelable = true;

        public interface OnPrepareListViewListener {
            void onPrepareListView(ListView listView);
        }

        public AlertParams(Context context) {
            this.mContext = context;
            this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void createListView(final AlertController alertController) {
            int i;
            ListAdapter simpleCursorAdapter;
            final RecycleListView recycleListView = (RecycleListView) this.mInflater.inflate(alertController.mListLayout, (ViewGroup) null);
            if (this.mIsMultiChoice) {
                if (this.mCursor == null) {
                    simpleCursorAdapter = new ArrayAdapter<CharSequence>(this.mContext, alertController.mMultiChoiceItemLayout, R.id.z_z_res_0x7f0aab61, this.mItems) { // from class: com.bytedance.ies.uikit.dialog.AlertController.AlertParams.1
                        @Override // android.widget.ArrayAdapter, android.widget.Adapter
                        public View getView(int i2, View view, ViewGroup viewGroup) {
                            View view2 = super.getView(i2, view, viewGroup);
                            boolean[] zArr = AlertParams.this.mCheckedItems;
                            if (zArr != null && zArr[i2]) {
                                recycleListView.setItemChecked(i2, true);
                            }
                            return view2;
                        }
                    };
                } else {
                    simpleCursorAdapter = new CursorAdapter(this.mContext, this.mCursor, false) { // from class: com.bytedance.ies.uikit.dialog.AlertController.AlertParams.2
                        public final int mIsCheckedIndex;
                        public final int mLabelIndex;

                        @Override // android.widget.CursorAdapter
                        public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(AlertParams.this.mInflater, alertController.mMultiChoiceItemLayout, viewGroup, false);
                        }

                        @Override // android.widget.CursorAdapter
                        public void bindView(View view, Context context, Cursor cursor) {
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_z_res_0x7f0aab61)).setText(cursor.getString(this.mLabelIndex));
                            RecycleListView recycleListView2 = recycleListView;
                            int position = cursor.getPosition();
                            boolean z = true;
                            if (cursor.getInt(this.mIsCheckedIndex) != 1) {
                                z = false;
                            }
                            recycleListView2.setItemChecked(position, z);
                        }

                        {
                            Cursor cursor = getCursor();
                            this.mLabelIndex = cursor.getColumnIndexOrThrow(AlertParams.this.mLabelColumn);
                            this.mIsCheckedIndex = cursor.getColumnIndexOrThrow(AlertParams.this.mIsCheckedColumn);
                        }
                    };
                }
            } else {
                if (this.mIsSingleChoice) {
                    i = alertController.mSingleChoiceItemLayout;
                } else {
                    i = alertController.mListItemLayout;
                }
                if (this.mCursor == null) {
                    simpleCursorAdapter = this.mAdapter;
                    if (simpleCursorAdapter == null) {
                        simpleCursorAdapter = new CheckedItemAdapter(this.mContext, i, R.id.z_z_res_0x7f0aab61, this.mItems);
                    }
                } else {
                    simpleCursorAdapter = new SimpleCursorAdapter(this.mContext, i, this.mCursor, new String[]{this.mLabelColumn}, new int[]{R.id.z_z_res_0x7f0aab61});
                }
            }
            OnPrepareListViewListener onPrepareListViewListener = this.mOnPrepareListViewListener;
            if (onPrepareListViewListener != null) {
                onPrepareListViewListener.onPrepareListView(recycleListView);
            }
            alertController.mAdapter = simpleCursorAdapter;
            alertController.mCheckedItem = this.mCheckedItem;
            if (this.mOnClickListener != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(recycleListView, new AdapterView.OnItemClickListener() { // from class: com.bytedance.ies.uikit.dialog.AlertController.AlertParams.3
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                        AlertParams.this.mOnClickListener.onClick(alertController.mDialogInterface, i2);
                        if (!AlertParams.this.mIsSingleChoice) {
                            alertController.mDialogInterface.dismiss();
                        }
                    }
                });
            } else if (this.mOnCheckboxClickListener != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(recycleListView, new AdapterView.OnItemClickListener() { // from class: com.bytedance.ies.uikit.dialog.AlertController.AlertParams.4
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                        boolean[] zArr = AlertParams.this.mCheckedItems;
                        if (zArr != null) {
                            zArr[i2] = recycleListView.isItemChecked(i2);
                        }
                        AlertParams.this.mOnCheckboxClickListener.onClick(alertController.mDialogInterface, i2, recycleListView.isItemChecked(i2));
                    }
                });
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.mOnItemSelectedListener;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.mIsSingleChoice) {
                recycleListView.setChoiceMode(1);
            } else if (this.mIsMultiChoice) {
                recycleListView.setChoiceMode(2);
            }
            recycleListView.mRecycleOnMeasure = this.mRecycleOnMeasure;
            alertController.mListView = recycleListView;
        }

        public void apply(AlertController alertController) {
            View view = this.mCustomTitleView;
            if (view != null) {
                alertController.setCustomTitle(view);
            } else {
                CharSequence charSequence = this.mTitle;
                if (charSequence != null) {
                    alertController.setTitle(charSequence);
                }
                Drawable drawable = this.mIcon;
                if (drawable != null) {
                    alertController.setIcon(drawable);
                }
                int i = this.mIconId;
                if (i != 0) {
                    alertController.setIcon(i);
                }
                int i2 = this.mIconAttrId;
                if (i2 != 0) {
                    alertController.setIcon(alertController.getIconAttributeResId(i2));
                }
            }
            CharSequence charSequence2 = this.mMessage;
            if (charSequence2 != null) {
                alertController.setMessage(charSequence2);
            }
            CharSequence charSequence3 = this.mPositiveButtonText;
            if (charSequence3 != null) {
                alertController.setButton(-1, charSequence3, this.mPositiveButtonListener, null);
            }
            CharSequence charSequence4 = this.mNegativeButtonText;
            if (charSequence4 != null) {
                alertController.setButton(-2, charSequence4, this.mNegativeButtonListener, null);
            }
            CharSequence charSequence5 = this.mNeutralButtonText;
            if (charSequence5 != null) {
                alertController.setButton(-3, charSequence5, this.mNeutralButtonListener, null);
            }
            if (this.mForceInverseBackground) {
                alertController.setInverseBackgroundForced(true);
            }
            if (this.mItems != null || this.mCursor != null || this.mAdapter != null) {
                createListView(alertController);
            }
            View view2 = this.mView;
            if (view2 != null) {
                if (this.mViewSpacingSpecified) {
                    alertController.setView(view2, this.mViewSpacingLeft, this.mViewSpacingTop, this.mViewSpacingRight, this.mViewSpacingBottom);
                    return;
                } else {
                    alertController.setView(view2);
                    return;
                }
            }
            int i3 = this.mViewLayoutResId;
            if (i3 == 0) {
                return;
            }
            alertController.setView(i3);
        }
    }

    public Button getButton(int i) {
        if (i != -3) {
            if (i != -2) {
                if (i != -1) {
                    return null;
                }
                return this.mButtonPositive;
            }
            return this.mButtonNegative;
        }
        return this.mButtonNeutral;
    }

    public int getIconAttributeResId(int i) {
        TypedValue typedValue = new TypedValue();
        this.mContext.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    public void setIcon(int i) {
        this.mIcon = null;
        this.mIconId = i;
        ImageView imageView = this.mIconView;
        if (imageView != null) {
            if (i != 0) {
                imageView.setImageResource(i);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public static boolean canTextInput(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (canTextInput(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void centerButton(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.om5);
        if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.v9__res_0x7f0a9184);
        if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2.setVisibility(0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.mIcon = drawable;
        this.mIconId = 0;
        ImageView imageView = this.mIconView;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    private void setupContent(ViewGroup viewGroup) {
        ScrollView scrollView = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.fn);
        this.mScrollView = scrollView;
        scrollView.setFocusable(false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.nhr);
        this.mMessageView = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.mMessage;
        if (charSequence != null) {
            textView.setText(charSequence);
        } else {
            textView.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mScrollView, this.mMessageView);
            if (this.mListView != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.mScrollView.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(this.mScrollView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup2, iIndexOfChild);
                viewGroup2.addView(this.mListView, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroup.setVisibility(8);
            }
        }
        final View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.fm);
        final View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.fl);
        if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null || viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2 != null) {
            if (this.mMessage != null) {
                TimonTransmit.android_view_View_post(this.mScrollView, new Runnable() { // from class: com.bytedance.ies.uikit.dialog.AlertController.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AlertController.manageScrollIndicators(AlertController.this.mScrollView, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2);
                    }
                });
                return;
            }
            ListView listView = this.mListView;
            if (listView != null) {
                listView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.bytedance.ies.uikit.dialog.AlertController.4
                    @Override // android.widget.AbsListView.OnScrollListener
                    public void onScrollStateChanged(AbsListView absListView, int i) {
                    }

                    @Override // android.widget.AbsListView.OnScrollListener
                    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                        AlertController.manageScrollIndicators(absListView, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2);
                    }
                });
                TimonTransmit.android_view_View_post(this.mListView, new Runnable() { // from class: com.bytedance.ies.uikit.dialog.AlertController.5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AlertController.manageScrollIndicators(AlertController.this.mListView, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2);
                    }
                });
                return;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2);
        }
    }

    private boolean setupTitle(ViewGroup viewGroup) {
        if (this.mCustomTitleView != null) {
            viewGroup.addView(this.mCustomTitleView, 0, new ViewGroup.LayoutParams(-1, -2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.ij).setVisibility(8);
            return true;
        }
        this.mIconView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.icon);
        if (!TextUtils.isEmpty(this.mTitle)) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.h);
            this.mTitleView = textView;
            textView.setText(this.mTitle);
            int i = this.mIconId;
            if (i != 0) {
                this.mIconView.setImageResource(i);
                return true;
            }
            Drawable drawable = this.mIcon;
            if (drawable != null) {
                this.mIconView.setImageDrawable(drawable);
                return true;
            }
            this.mTitleView.setPadding(this.mIconView.getPaddingLeft(), this.mIconView.getPaddingTop(), this.mIconView.getPaddingRight(), this.mIconView.getPaddingBottom());
            this.mIconView.setVisibility(8);
            return true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.ij).setVisibility(8);
        this.mIconView.setVisibility(8);
        viewGroup.setVisibility(8);
        return false;
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.mScrollView;
        if (scrollView != null && scrollView.executeKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.mScrollView;
        if (scrollView != null && scrollView.executeKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public static void manageScrollIndicators(View view, View view2, View view3) {
        int i;
        int i2 = 0;
        if (view2 != null) {
            if (view.canScrollVertically(-1)) {
                i = 0;
            } else {
                i = 4;
            }
            view2.setVisibility(i);
        }
        if (view3 != null) {
            if (!view.canScrollVertically(1)) {
                i2 = 4;
            }
            view3.setVisibility(i2);
        }
    }

    public AlertController(Context context, DialogInterface dialogInterface, Window window) {
        this.mContext = context;
        this.mDialogInterface = dialogInterface;
        this.mWindow = window;
        ButtonHandler buttonHandler = new ButtonHandler(dialogInterface);
        QmiHandler.setName2(buttonHandler, "AlertController_<init>_mHandler");
        this.mHandler = buttonHandler;
        this.mAlertDialogLayout = R.layout.__res_0x7f0d3589;
        this.mButtonPanelSideLayout = 0;
        this.mListLayout = R.layout.__res_0x7f0d358a;
        this.mMultiChoiceItemLayout = R.layout.__res_0x7f0d358c;
        this.mSingleChoiceItemLayout = R.layout.__res_0x7f0d358d;
        this.mListItemLayout = R.layout.__res_0x7f0d358b;
    }

    public static class CheckedItemAdapter extends ArrayAdapter<CharSequence> {
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }

        public CheckedItemAdapter(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super(context, i, i2, charSequenceArr);
        }
    }

    public void setButton(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message) {
        if (message == null && onClickListener != null) {
            message = this.mHandler.obtainMessage(i, onClickListener);
        }
        if (i != -3) {
            if (i != -2) {
                if (i == -1) {
                    this.mButtonPositiveText = charSequence;
                    this.mButtonPositiveMessage = message;
                    return;
                }
                throw new IllegalArgumentException("Button does not exist");
            }
            this.mButtonNegativeText = charSequence;
            this.mButtonNegativeMessage = message;
            return;
        }
        this.mButtonNeutralText = charSequence;
        this.mButtonNeutralMessage = message;
    }

    public void setView(View view, int i, int i2, int i3, int i4) {
        this.mView = view;
        this.mViewLayoutResId = 0;
        this.mViewSpacingSpecified = true;
        this.mViewSpacingLeft = i;
        this.mViewSpacingTop = i2;
        this.mViewSpacingRight = i3;
        this.mViewSpacingBottom = i4;
    }

    private void setBackground(TypedArray typedArray, View view, View view2, View view3, View view4, boolean z, boolean z2, boolean z3) {
        ListAdapter listAdapter;
        ListView listView = this.mListView;
        if (listView != null && (listAdapter = this.mAdapter) != null) {
            listView.setAdapter(listAdapter);
            int i = this.mCheckedItem;
            if (i > -1) {
                listView.setItemChecked(i, true);
                listView.setSelection(i);
            }
        }
    }
}
