package com.ss.android.ugc.aweme.memories.cloudalbum.ui;

import X.C1273304ro;
import X.C1363400lTT;
import X.C1364805Fr;
import X.C1395850mJo;
import X.InterfaceC1363420lTV;
import X.InterfaceC1395860mJp;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import com.ss.android.ugc.aweme.memories.cloudalbum.ui.EcEditTitleDialog;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class EcEditTitleDialog extends BottomSheetDialog implements InterfaceC1363420lTV {
    public static final C1395850mJo Companion = new Object() { // from class: X.0mJo
    };
    public final Activity activity;
    public final long albumId;
    public final boolean autoDismiss;
    public View bottomSheet;
    public final InterfaceC1395860mJp callback;
    public final Lazy content$delegate;
    public final Lazy coordinator$delegate;
    public final String cover;
    public String curTitle;
    public final ViewTreeObserver.OnGlobalLayoutListener layoutListener;
    public final Lazy navigationBarHeight$delegate;
    public final String originTitle;
    public boolean overLengthLimit;
    public final Lazy rootView$delegate;
    public int rootViewVisibleHeight;

    @Override // X.InterfaceC1363420lTV
    public void keyBoardModify(int i) {
    }

    public final Activity getActivity() {
        return this.activity;
    }

    private final View getContent() {
        return (View) this.content$delegate.getValue();
    }

    private final int getNavigationBarHeight() {
        return ((Number) this.navigationBarHeight$delegate.getValue()).intValue();
    }

    public final View getCoordinator() {
        return (View) this.coordinator$delegate.getValue();
    }

    public final LinearLayout getRootView() {
        return (LinearLayout) this.rootView$delegate.getValue();
    }

    private final boolean isBigCoordinator() {
        if (getContent() != null && getCoordinator() != null) {
            View content = getContent();
            Intrinsics.checkNotNull(content);
            int height = content.getHeight();
            Intrinsics.checkNotNull(getCoordinator());
            if (height - r0.getHeight() <= getNavigationBarHeight() + UIUtils.dip2Px(50.0f)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void initWidgets() {
        TextView textView;
        SmartImageView smartImageView = (SmartImageView) findViewById(R.id.b3);
        if (smartImageView != null) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            builderNewBuilder.cornersRadius(UIUtils.dip2Px(context, 4.0f));
            smartImageView.setCircleOptions(builderNewBuilder.build());
        }
        ImageView imageView = null;
        if (smartImageView != null) {
            long j = this.albumId;
            if (j <= -1 && this.cover == null) {
                smartImageView.setImageResource(R.drawable.__res_0x7f081708);
            } else if (j <= -1) {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(FileAdapterUtils.LJII(this.cover));
                lightenImageRequestBuilderLIZJ.into(smartImageView);
                ScaleType scaleType = ScaleType.CENTER_CROP;
                lightenImageRequestBuilderLIZJ.actualImageScaleType(scaleType);
                lightenImageRequestBuilderLIZJ.LJIILL = R.drawable.__res_0x7f081708;
                lightenImageRequestBuilderLIZJ.LJIJ = scaleType;
                int width = smartImageView.getWidth();
                int height = smartImageView.getHeight();
                lightenImageRequestBuilderLIZJ.LJIILIIL = width;
                lightenImageRequestBuilderLIZJ.LJIILJJIL = height;
                lightenImageRequestBuilderLIZJ.display();
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(smartImageView, null), 3, null);
            }
        }
        TextView textView2 = (TextView) findViewById(R.id.xhg);
        View viewFindViewById = findViewById(R.id.m5b);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new DebounceOnClickListener() { // from class: X.0mJn
                {
                    super(1000L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    C0LAZ.LIZ(this.a);
                    this.a.callback.onCanceled();
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.cct);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new DebounceOnClickListener() { // from class: X.0mJl
                {
                    super(1000L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    EcEditTitleDialog ecEditTitleDialog = this.a;
                    if (ecEditTitleDialog.autoDismiss) {
                        C0LAZ.LIZ(ecEditTitleDialog);
                    }
                    EcEditTitleDialog ecEditTitleDialog2 = this.a;
                    if (ecEditTitleDialog2.curTitle == null) {
                        ecEditTitleDialog2.curTitle = "未命名相册";
                    }
                    InterfaceC1395860mJp interfaceC1395860mJp = ecEditTitleDialog2.callback;
                    String str = ecEditTitleDialog2.curTitle;
                    Intrinsics.checkNotNull(str);
                    interfaceC1395860mJp.LIZ(str);
                }
            });
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.cc__res_0x7f0a13c3);
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.ccp);
        } else {
            textView = null;
        }
        final EditText editText = (EditText) findViewById(R.id.hyh);
        if (editText != null) {
            editText.setFilters(new C1364805Fr[]{new InputFilter() { // from class: X.05Fr
                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                    Intrinsics.checkNotNull(spanned);
                    int length = 20 - (spanned.length() - (i4 - i3));
                    int i5 = i2 - i;
                    if (length < i5) {
                        CreativeStyleToastFactory.LIZJ(editText.getContext(), editText.getContext().getString(R.string.__res_0x7f11153f));
                    }
                    if (length <= 0) {
                        return "";
                    }
                    if (length >= i5) {
                        return null;
                    }
                    int i6 = length + i;
                    Intrinsics.checkNotNull(charSequence);
                    if (Character.isHighSurrogate(charSequence.charAt(i6 - 1)) && i6 - 1 == i) {
                        return "";
                    }
                    return charSequence.subSequence(i, i6);
                }
            }});
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0mJm
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    EcEditTitleDialog ecEditTitleDialog = this.a;
                    String string = editText.getText().toString();
                    if (string.length() <= 0) {
                        string = null;
                    }
                    ecEditTitleDialog.curTitle = string;
                }
            });
        }
        if (this.originTitle != null) {
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f111500);
            }
            if (editText != null) {
                editText.setText(this.originTitle);
            }
            if (textView != null) {
                textView.setText(R.string.__res_0x7f11150c);
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        } else {
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f1114e6);
            }
            if (textView != null) {
                textView.setText(R.string.__res_0x7f11152d);
            }
            if (imageView != null) {
                imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f083102));
            }
        }
        if (editText != null) {
            editText.requestFocus();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.ui.EcEditTitleDialog$initWidgets$1", f = "EcEditTitleDialog.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.ui.EcEditTitleDialog$initWidgets$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ SmartImageView $coverView;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SmartImageView smartImageView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$coverView = smartImageView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EcEditTitleDialog.this.new AnonymousClass1(this.$coverView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
                CloudAlbumInnerService cloudAlbumInnerService2 = CloudAlbumInnerService.LJII;
                EcEditTitleDialog ecEditTitleDialog = EcEditTitleDialog.this;
                long j = ecEditTitleDialog.albumId;
                ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(ecEditTitleDialog, this.$coverView, 173);
                ALambdaS485S0200000_12 aLambdaS485S0200000_122 = new ALambdaS485S0200000_12(EcEditTitleDialog.this, this.$coverView, 174);
                this.label = 1;
                if (cloudAlbumInnerService2.LJIJJ(j, aLambdaS485S0200000_12, aLambdaS485S0200000_122, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC1363420lTV
    public void keyBoardHide(int i) {
        ViewTreeObserver viewTreeObserver;
        Integer numValueOf;
        View view;
        if (!isBigCoordinator()) {
            return;
        }
        View view2 = this.bottomSheet;
        if (view2 != null && (numValueOf = Integer.valueOf(view2.getHeight())) != null && getCoordinator() != null && (view = this.bottomSheet) != null) {
            Intrinsics.checkNotNull(getCoordinator());
            view.setY(r0.getHeight() - numValueOf.intValue());
        }
        View view3 = this.bottomSheet;
        if (view3 != null && (viewTreeObserver = view3.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.layoutListener);
        }
    }

    @Override // X.InterfaceC1363420lTV
    public void keyBoardShow(int i) {
        ViewTreeObserver viewTreeObserver;
        Integer numValueOf;
        View view;
        if (!isBigCoordinator()) {
            return;
        }
        View view2 = this.bottomSheet;
        if (view2 != null && (numValueOf = Integer.valueOf(view2.getHeight())) != null && getCoordinator() != null && (view = this.bottomSheet) != null) {
            Intrinsics.checkNotNull(getCoordinator());
            view.setY((r0.getHeight() - i) - numValueOf.intValue());
        }
        View view3 = this.bottomSheet;
        if (view3 != null && (viewTreeObserver = view3.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.layoutListener);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        ViewTreeObserver viewTreeObserver;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0b6e);
        LinearLayout rootView = getRootView();
        if (rootView != null && (viewTreeObserver = rootView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0mJk
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    LinearLayout rootView2;
                    ViewTreeObserver viewTreeObserver2;
                    if (this.a.rootViewVisibleHeight == 0) {
                        Rect rect = new Rect();
                        LinearLayout rootView3 = this.a.getRootView();
                        if (rootView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(rootView3, rect);
                        }
                        this.a.rootViewVisibleHeight = rect.height();
                    }
                    EcEditTitleDialog ecEditTitleDialog = this.a;
                    if (ecEditTitleDialog.rootViewVisibleHeight > 0 && (rootView2 = ecEditTitleDialog.getRootView()) != null && (viewTreeObserver2 = rootView2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                }
            });
        }
        LinearLayout rootView2 = getRootView();
        if (rootView2 == null) {
            return;
        }
        C1273304ro.LIZ(this, rootView2);
        View viewFindViewById = super.findViewById(R.id.ehu);
        this.bottomSheet = viewFindViewById;
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0BCk
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View p0, float f) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View p0, int i) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                if (i == 1) {
                    bottomSheetBehaviorFrom.setState(3);
                }
            }
        });
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0BJb
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "EcEditTitleDialog$onCreate$3_onShow");
                final BottomSheetBehavior<View> bottomSheetBehavior = bottomSheetBehaviorFrom;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0BJa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        bottomSheetBehavior.setState(3);
                    }
                }, 0L);
            }
        });
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(21);
        }
        new C1363400lTT(null, null, getWindow()).LIZIZ(this);
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, -1);
        }
        initWidgets();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcEditTitleDialog(Activity activity, InterfaceC1395860mJp callback, String str, long j, String str2, boolean z) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.activity = activity;
        this.callback = callback;
        this.cover = str;
        this.albumId = j;
        this.originTitle = str2;
        this.autoDismiss = z;
        this.curTitle = str2;
        this.coordinator$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 509));
        this.content$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 508));
        this.navigationBarHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        this.rootView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.layoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0mJj
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Integer numValueOf;
                EcEditTitleDialog ecEditTitleDialog;
                View view;
                Rect rect = new Rect();
                LinearLayout rootView = this.a.getRootView();
                if (rootView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(rootView, rect);
                }
                int iHeight = rect.height();
                EcEditTitleDialog ecEditTitleDialog2 = this.a;
                int i = ecEditTitleDialog2.rootViewVisibleHeight - iHeight;
                View view2 = ecEditTitleDialog2.bottomSheet;
                if (view2 != null && (numValueOf = Integer.valueOf(view2.getHeight())) != null && this.a.getCoordinator() != null && (view = (ecEditTitleDialog = this.a).bottomSheet) != null) {
                    Intrinsics.checkNotNull(ecEditTitleDialog.getCoordinator());
                    view.setY((r0.getHeight() - i) - numValueOf.intValue());
                }
            }
        };
    }
}
