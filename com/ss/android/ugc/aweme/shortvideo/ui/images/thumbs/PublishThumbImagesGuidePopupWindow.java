package com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs;

import X.C0U4X;
import X.C1682550tmE;
import X.C770480U4d;
import X.C770490U4e;
import X.HandlerC285110Azi;
import Y.AConsumerS105S0100000_18;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class PublishThumbImagesGuidePopupWindow {
    public final LifecycleOwner LIZ;
    public Disposable LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TrianglePosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TrianglePosition[] $VALUES;
        public static final TrianglePosition CENTER_BOTTOM;
        public static final TrianglePosition CENTER_TOP;
        public static final TrianglePosition LEFT_TOP;
        public int value;

        public static EnumEntries<TrianglePosition> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static TrianglePosition[] values() {
            return (TrianglePosition[]) $VALUES.clone();
        }

        static {
            TrianglePosition trianglePosition = new TrianglePosition("LEFT_TOP", 0, 0);
            LEFT_TOP = trianglePosition;
            TrianglePosition trianglePosition2 = new TrianglePosition("CENTER_TOP", 1, 1);
            CENTER_TOP = trianglePosition2;
            TrianglePosition trianglePosition3 = new TrianglePosition("CENTER_BOTTOM", 2, -1);
            CENTER_BOTTOM = trianglePosition3;
            TrianglePosition[] trianglePositionArr = {trianglePosition, trianglePosition2, trianglePosition3};
            $VALUES = trianglePositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(trianglePositionArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static TrianglePosition valueOf(String str) {
            return (TrianglePosition) Enum.valueOf(TrianglePosition.class, str);
        }

        public TrianglePosition(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WindowPosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WindowPosition[] $VALUES;
        public static final WindowPosition CENTER;
        public static final WindowPosition CENTER_DOWN;
        public static final WindowPosition CENTER_TOP;
        public int value;

        public static EnumEntries<WindowPosition> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static WindowPosition[] values() {
            return (WindowPosition[]) $VALUES.clone();
        }

        static {
            WindowPosition windowPosition = new WindowPosition("CENTER_TOP", 0, 0);
            CENTER_TOP = windowPosition;
            WindowPosition windowPosition2 = new WindowPosition("CENTER", 1, 1);
            CENTER = windowPosition2;
            WindowPosition windowPosition3 = new WindowPosition("CENTER_DOWN", 2, 2);
            CENTER_DOWN = windowPosition3;
            WindowPosition[] windowPositionArr = {windowPosition, windowPosition2, windowPosition3};
            $VALUES = windowPositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(windowPositionArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static WindowPosition valueOf(String str) {
            return (WindowPosition) Enum.valueOf(WindowPosition.class, str);
        }

        public WindowPosition(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public PublishThumbImagesGuidePopupWindow(LifecycleOwner lifecycleonwer) {
        Intrinsics.checkNotNullParameter(lifecycleonwer, "lifecycleonwer");
        this.LIZ = lifecycleonwer;
    }

    public final void LIZ(Context context, final RecyclerView recyclerView, final int i, final C770480U4d popupWindowConfig) {
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(popupWindowConfig, "popupWindowConfig");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0333, (ViewGroup) null);
        final PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, false);
        popupWindow.setBackgroundDrawable(new ColorDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(false);
        if (i == 0) {
            i2 = R.style.__res_0x7f12090a;
        } else {
            i2 = R.style.__res_0x7f120909;
        }
        popupWindow.setAnimationStyle(i2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i8v);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ivv);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kb5);
        Integer num = popupWindowConfig.LIZJ;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            imageView.setImageResource(num.intValue());
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2eh_res_0x7f0ab8be)).setText(popupWindowConfig.LIZLLL);
        viewInflate.measure(0, 0);
        int measuredWidth = viewInflate.getMeasuredWidth();
        final int measuredHeight = viewInflate.getMeasuredHeight();
        if (popupWindowConfig.LIZ.getValue() >= 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.measure(0, 0);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        int i3 = C770490U4e.LIZ[popupWindowConfig.LIZ.ordinal()];
        if (i3 != 1) {
            if (i3 == 2 || i3 == 3) {
                layoutParams2.setMargins((int) UIUtils.dip2Px(context, 0.0f), 0, 0, 0);
                layoutParams2.gravity = 17;
                intRef.element = measuredWidth / 2;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            int iDip2Px = (int) UIUtils.dip2Px(context, 8.0f);
            layoutParams2.setMargins(iDip2Px, 0, 0, 0);
            layoutParams2.gravity = 8388611;
            intRef.element = iDip2Px + (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth() / 2);
        }
        this.LIZIZ = Observable.timer(popupWindowConfig.LJFF, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.PublishThumbImagesGuidePopupWindow$getPopupWindowAndShow$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                View view;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                int i4;
                int height;
                int width;
                int i5;
                int[] iArr = new int[2];
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lim)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, iArr);
                    int i6 = iArr[0];
                    int i7 = iArr[1];
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getWidth();
                    int height2 = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight() / 2) + i7;
                    int i8 = C0U4X.LIZ[popupWindowConfig.LIZIZ.ordinal()];
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 == 3) {
                                height = i7 + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight() + C1682550tmE.LIZIZ;
                                width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getWidth() / 2;
                                i5 = intRef.element;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            height = i7 - measuredHeight;
                            width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getWidth() / 2;
                            i5 = intRef.element;
                        }
                        i4 = i6 + (width - i5);
                    } else {
                        int width2 = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getWidth() / 2) - intRef.element;
                        if (popupWindowConfig.LIZ.getValue() < 0) {
                            height2 = ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight() / 2) - measuredHeight) + i7;
                        }
                        i4 = i6 + width2;
                        height = height2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 0, i4, height);
                    HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this.LIZ);
                    QmiHandler.setName2(handlerC285110Azi, "PublishThumbImagesGuidePopupWindow$getPopupWindowAndShow$2_invoke");
                    final PopupWindow popupWindow2 = popupWindow;
                    handlerC285110Azi.postDelayed(new Runnable() { // from class: X.0U4g
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                        }
                    }, popupWindowConfig.LJ);
                }
                return Unit.INSTANCE;
            }
        }, 29));
        this.LIZ.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0U4f
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                Disposable disposable = this.a.LIZIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.a.LIZ.getLifecycle().removeObserver(this);
            }
        });
    }
}
