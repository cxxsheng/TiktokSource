package com.ss.android.ugc.aweme.shortvideo.uikit.impl;

import X.C676260QXt;
import X.C677850Qbc;
import X.C677860Qbd;
import X.InterfaceC1396420mKj;
import X.InterfaceC683340QkT;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class CreativeStyleToastServiceImpl implements InterfaceC1396420mKj {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(467));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(946));

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.shortvideo.uikit.impl.CreativeStyleToastServiceImpl$creativeToast$1] */
    @Override // X.InterfaceC1396420mKj
    public final CreativeStyleToastServiceImpl$creativeToast$1 LIZ(final Context context, final C677850Qbc toastBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(toastBuilder, "toastBuilder");
        return new InterfaceC683340QkT() { // from class: com.ss.android.ugc.aweme.shortvideo.uikit.impl.CreativeStyleToastServiceImpl$creativeToast$1
            public IDuxToastOperation LIZ;

            @Override // X.InterfaceC683340QkT
            public final void hide() {
                IDuxToastOperation iDuxToastOperation = this.LIZ;
                if (iDuxToastOperation != null) {
                    iDuxToastOperation.dismiss();
                }
            }

            /* JADX WARN: Type inference failed for: r0v76, types: [T, java.lang.String] */
            @Override // X.InterfaceC683340QkT
            public final void show() {
                List list;
                CreativeStyleToastServiceImpl creativeStyleToastServiceImpl = this;
                String str = toastBuilder.LIZ.LIZ;
                List list2 = (List) creativeStyleToastServiceImpl.LIZ.getValue();
                if (list2 != null && !list2.isEmpty() && str != null && str.length() != 0 && (list = (List) creativeStyleToastServiceImpl.LIZ.getValue()) != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) it.next(), true)) {
                            CreativeMonitorExperiment.LJII("filter_av_toast_text", new ALambdaS893S0100000_9(toastBuilder, 579));
                            return;
                        }
                    }
                }
                String str2 = toastBuilder.LIZ.LIZ;
                if ((str2 == null || str2.length() == 0) && toastBuilder.LIZ.LIZIZ == null) {
                    return;
                }
                final String str3 = toastBuilder.LIZ.LIZ;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                try {
                    StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                    Intrinsics.checkNotNull(stackTrace);
                    int i = 0;
                    int i2 = 0;
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        i2++;
                        String className = stackTraceElement.getClassName();
                        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) className, (CharSequence) "CreativeStyleToastFactory", false, 2, (Object) null)) {
                            i = i2;
                        }
                    }
                    if (i < stackTrace.length) {
                        StackTraceElement stackTraceElement2 = stackTrace[i];
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(stackTraceElement2.getClassName());
                        sb.append('-');
                        sb.append(stackTraceElement2.getLineNumber());
                        sb.append('-');
                        sb.append(stackTraceElement2.getMethodName());
                        objectRef.element = StringBuilderCache.release(sb);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uik.im.uik2", "toamo", "java/lang/Exception", ProfileManager.VERSION);
                }
                CreativeMonitorExperiment.LJII("av_uikit", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.uikit.impl.UIKitEventMonitorHelper$toastMonitor$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        int length;
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        String str4 = str3;
                        String str5 = "";
                        if (str4 == null) {
                            str4 = "";
                        }
                        creativeMobEvent.appendParam("msg", str4);
                        String str6 = str3;
                        if (str6 != null) {
                            length = str6.length();
                        } else {
                            length = 0;
                        }
                        creativeMobEvent.appendParam("msg_len", length);
                        String str7 = objectRef.element;
                        if (str7 != null) {
                            str5 = str7;
                        }
                        creativeMobEvent.appendParam("trace", str5);
                        creativeMobEvent.appendParam("type", 5);
                        return Unit.INSTANCE;
                    }
                });
                DuxToastContent duxToastTextContent = new DuxToastContent.DuxToastTextContent("");
                C677850Qbc c677850Qbc = toastBuilder;
                String str4 = c677850Qbc.LIZ.LIZ;
                if (str4 != null) {
                    duxToastTextContent = new DuxToastContent.DuxToastTextContent(str4);
                    Drawable drawable = c677850Qbc.LIZ.LIZLLL;
                    if (drawable != null) {
                        duxToastTextContent = new DuxToastContent.DuxToastTextAndTopImageContent(str4, drawable);
                        Drawable drawable2 = c677850Qbc.LIZ.LJ;
                        if (drawable2 != null) {
                            duxToastTextContent = new DuxToastContent.DuxToastTextAndTopLeftImageContent(str4, drawable2, drawable);
                        }
                    }
                    Drawable drawable3 = c677850Qbc.LIZ.LJ;
                    if (drawable3 != null) {
                        duxToastTextContent = new DuxToastContent.DuxToastTextAndLeftImageContent(str4, drawable3);
                        Drawable drawable4 = c677850Qbc.LIZ.LIZLLL;
                        if (drawable4 != null) {
                            duxToastTextContent = new DuxToastContent.DuxToastTextAndTopLeftImageContent(str4, drawable3, drawable4);
                        }
                    }
                }
                View view = toastBuilder.LIZ.LIZIZ;
                if (view != null) {
                    duxToastTextContent = new DuxToastContent.DuxToastCustomContent(view);
                }
                DuxToastLocation duxToastCenterLocation = new DuxToastCenterLocation(0, 0);
                if (((Number) this.LIZIZ.getValue()).intValue() != 0) {
                    duxToastCenterLocation = new DuxToastTopLocation(0, UnitUtils.dp2px(((Number) this.LIZIZ.getValue()).intValue()));
                }
                C676260QXt c676260QXt = toastBuilder.LIZ.LIZJ;
                if (c676260QXt != null) {
                    if (c676260QXt.LIZ == 17) {
                        duxToastCenterLocation = new DuxToastCenterLocation(UnitUtils.dp2px(c676260QXt.LIZIZ), UnitUtils.dp2px(c676260QXt.LIZJ));
                    }
                    if (c676260QXt.LIZ == 48) {
                        duxToastCenterLocation = new DuxToastTopLocation(UnitUtils.dp2px(c676260QXt.LIZIZ), UnitUtils.dp2px(c676260QXt.LIZJ));
                    }
                }
                if (duxToastTextContent instanceof DuxToastContent.DuxToastCustomContent) {
                    Context context2 = context;
                    if (context2 instanceof Activity) {
                        PopupToast popupToast = new PopupToast(context2, ((DuxToastContent.DuxToastCustomContent) duxToastTextContent).getView());
                        Window window = popupToast.LIZLLL.getWindow();
                        Intrinsics.checkNotNull(window);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8);
                        Window window2 = popupToast.LIZLLL.getWindow();
                        Intrinsics.checkNotNull(window2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 32);
                        Window window3 = popupToast.LIZLLL.getWindow();
                        Intrinsics.checkNotNull(window3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window3, 16);
                        popupToast.setShowOffset(duxToastCenterLocation.getX(), duxToastCenterLocation.getY());
                        Function1<? super Boolean, Unit> isToastShowing = toastBuilder.LIZ.LJII;
                        Intrinsics.checkNotNullParameter(isToastShowing, "isToastShowing");
                        popupToast.LJIILLIIL = isToastShowing;
                        int i3 = toastBuilder.LIZ.LJFF;
                        if (i3 == 0 || i3 == 1) {
                            i3 = ReportExperiment.REPORT_RANDOM_MAX;
                        }
                        popupToast.makeShow(i3, duxToastCenterLocation.getGravity());
                        DuxToast.lastShownPopup = new WeakReference<>(popupToast);
                        this.LIZ = popupToast;
                        if (toastBuilder.LIZ.LJIIIIZZ) {
                            popupToast.allowClickable();
                            return;
                        }
                        return;
                    }
                    return;
                }
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                C677860Qbd c677860Qbd = toastBuilder.LIZ;
                this.LIZ = DuxToastV2.makeShowSystemToast$default(duxToastV2, context, c677860Qbd.LIZ, c677860Qbd.LIZLLL, c677860Qbd.LJ, c677860Qbd.LJFF, c677860Qbd.LJI, duxToastCenterLocation, false, 128, null);
            }
        };
    }
}
