package com.bytedance.livesdk.preview.base;

import X.AbstractC916820ZrB;
import X.C1627510sLS;
import X.C916810ZrA;
import X.C924710a3u;
import X.C924740a3x;
import X.C924750a3y;
import X.C924760a3z;
import X.C924770a40;
import X.C924780a41;
import X.C924790a42;
import X.C924810a44;
import X.C924820a45;
import X.C925820a5h;
import X.C925830a5i;
import X.C925840a5j;
import X.C925880a5n;
import X.InterfaceC920150ZwY;
import X.InterfaceC924720a3v;
import X.InterfaceC924900a4D;
import X.InterfaceC925400a51;
import X.InterfaceC942420aWT;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.livesdk.preview.LivePreviewVHMonitor;
import com.bytedance.livesdk.preview.event.VHEvent;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS166S0101000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class VHWidget extends AbsMergeWidget {
    public InterfaceC924720a3v c;
    public VHPreviewContext d;
    public C916810ZrA e;
    public InterfaceC925400a51 f;
    public VHWidget h;
    public View i;
    public boolean j;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public SlideAnimModeManager f7897m;
    public C924710a3u n;
    public final String a = "VHWidget";
    public final LinkedList<ViewGroup> b = new LinkedList<>();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(617));
    public volatile boolean l = true;

    public String Hh() {
        return "";
    }

    public View Ih() {
        return null;
    }

    public int Jh() {
        return 0;
    }

    public abstract void Qh(Room room);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return 0;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final boolean isPreviewWidget() {
        return true;
    }

    public void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract void ti();

    public void wh() {
        this.j = false;
    }

    public int zh() {
        return 0;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final InterfaceC924900a4D getSubService() {
        return new InterfaceC924900a4D() { // from class: X.0a3w
            @Override // X.InterfaceC924900a4D
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                ALogger.e("VHWidget", throwable);
            }
        };
    }

    public final VHPreviewContext Eh() {
        VHPreviewContext vHPreviewContext = this.d;
        if (vHPreviewContext != null) {
            return vHPreviewContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("previewContext");
        return null;
    }

    public final C916810ZrA Fh() {
        C916810ZrA c916810ZrA = this.e;
        if (c916810ZrA != null) {
            return c916810ZrA;
        }
        Intrinsics.throwUninitializedPropertyAccessException("priorityManager");
        return null;
    }

    public final InterfaceC924720a3v Kh() {
        InterfaceC924720a3v interfaceC924720a3v = this.c;
        if (interfaceC924720a3v != null) {
            return interfaceC924720a3v;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vmManager");
        return null;
    }

    public void Rh() {
        ji(new ALambdaS853S0100000_22(this, 473));
    }

    public void Wh() {
        ji(new ALambdaS853S0100000_22(this, 474));
    }

    public void Xh() {
        ji(new ALambdaS853S0100000_22(this, 475));
    }

    public void Yh() {
        ji(new ALambdaS853S0100000_22(this, 476));
    }

    public void Zh() {
        ji(new ALambdaS853S0100000_22(this, 477));
    }

    public void bi() {
        ji(new ALambdaS853S0100000_22(this, 479));
    }

    public void ci() {
        ji(new ALambdaS853S0100000_22(this, 480));
    }

    public void gi() {
        ji(new ALambdaS853S0100000_22(this, 482));
        this.j = true;
    }

    public void hi() {
        ji(new ALambdaS853S0100000_22(this, 483));
        this.j = false;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        SlideAnimModeManager slideAnimModeManager = this.f7897m;
        if (slideAnimModeManager != null && (disposable = slideAnimModeManager.LIZIZ) != null) {
            disposable.dispose();
        }
    }

    public void unLoad() {
        ji(new ALambdaS853S0100000_22(this, 484));
    }

    public final String Lh() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getMergeTag());
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final boolean Oh() {
        String str = Eh().j;
        if (!TextUtils.equals(str, "homepage_tablive") && !TextUtils.equals(str, "homepage_xlive")) {
            return false;
        }
        return true;
    }

    public void ei() {
        ti();
        wh();
        ji(new ALambdaS853S0100000_22(this, 481));
    }

    public void xh() {
        SlideAnimModeManager slideAnimModeManager;
        if (this.f7897m == null) {
            View viewIh = Ih();
            if (viewIh != null) {
                slideAnimModeManager = new SlideAnimModeManager(viewIh, Eh());
            } else {
                slideAnimModeManager = null;
            }
            this.f7897m = slideAnimModeManager;
        }
    }

    public final void ki() {
        Room room;
        int iIntValue;
        Integer num;
        if (this.n == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getMergeTag());
        sb.append("  reBind  ");
        sb.append(this.n);
        ALogger.d("VHWidget", StringBuilderCache.release(sb));
        C924710a3u c924710a3u = this.n;
        int iIntValue2 = 0;
        if (c924710a3u != null && c924710a3u.LIZIZ) {
            Zh();
        }
        C924710a3u c924710a3u2 = this.n;
        if (c924710a3u2 != null && c924710a3u2.LIZJ) {
            hi();
        }
        ti();
        C924710a3u c924710a3u3 = this.n;
        if (c924710a3u3 != null) {
            room = c924710a3u3.LIZ;
        } else {
            room = null;
        }
        Qh(room);
        C924710a3u c924710a3u4 = this.n;
        if (c924710a3u4 != null && c924710a3u4.LIZJ) {
            gi();
        }
        C924710a3u c924710a3u5 = this.n;
        if (c924710a3u5 != null && c924710a3u5.LIZIZ) {
            Yh();
        }
        C924710a3u c924710a3u6 = this.n;
        if (c924710a3u6 != null && c924710a3u6.LIZLLL) {
            Integer num2 = c924710a3u6.LJFF;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            Th(iIntValue);
            C924710a3u c924710a3u7 = this.n;
            if (c924710a3u7 != null && (num = c924710a3u7.LJ) != null) {
                iIntValue2 = num.intValue();
            }
            Sh(iIntValue2);
        }
    }

    public final <T extends C1627510sLS> T Nh(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return (T) Kh().LIZ(cls);
    }

    @Deprecated(message = "页面切走会正常调用，但还是推荐用onHolderPauseP", replaceWith = @ReplaceWith(expression = "onHolderPauseP", imports = {}))
    public void Sh(int i) {
        ji(new ALambdaS166S0101000_22(this, i, 11));
    }

    public void Th(int i) {
        ji(new ALambdaS166S0101000_22(this, i, 12));
    }

    @Deprecated(message = "在切换底tab和顶tab回来后不会调用", replaceWith = @ReplaceWith(expression = "onHolderResumeP", imports = {}))
    public void Uh(int i) {
        ji(new ALambdaS166S0101000_22(this, i, 13));
    }

    public void Vh(int i) {
        ji(new ALambdaS166S0101000_22(this, i, 14));
    }

    public void ai(View view) {
        ji(new ALambdaS853S0100000_22(this, 478));
    }

    public final IMessage Ah(int i) {
        IWRDSMessageManager iWRDSMessageManager;
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (!(interfaceC920150ZwY instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) interfaceC920150ZwY) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(i);
    }

    public final IMessage Ch(String str) {
        IWRDSMessageManager iWRDSMessageManager;
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (!(interfaceC920150ZwY instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) interfaceC920150ZwY) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(str);
    }

    public final void ji(Function0<Unit> alog) {
        Intrinsics.checkNotNullParameter(alog, "alog");
        if (!((Boolean) Eh().E.getValue()).booleanValue()) {
            alog.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final void handleLifeEvent(VHEvent event) {
        Room room;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C924740a3x) {
            T t2 = ((C924740a3x) event).LIZ;
            if ((t2 instanceof Room) && (room = (Room) t2) != null) {
                this.n = new C924710a3u(room, 62);
                System.currentTimeMillis();
                xh();
                Qh(room);
                Lazy<LivePreviewVHMonitor> lazy = LivePreviewVHMonitor.LIZJ;
                return;
            }
            return;
        }
        if (event instanceof C924820a45) {
            ei();
            this.n = null;
            return;
        }
        if (event instanceof C925830a5i) {
            C924710a3u c924710a3u = this.n;
            if (c924710a3u != null) {
                c924710a3u.LIZIZ = true;
            }
            Yh();
            return;
        }
        if (event instanceof C925840a5j) {
            C924710a3u c924710a3u2 = this.n;
            if (c924710a3u2 != null) {
                c924710a3u2.LIZIZ = false;
            }
            Zh();
            return;
        }
        if (event instanceof VHEvent.OnViewHolderSelect) {
            C924710a3u c924710a3u3 = this.n;
            if (c924710a3u3 != null) {
                c924710a3u3.LIZJ = true;
            }
            gi();
            return;
        }
        if (event instanceof VHEvent.OnViewHolderUnSelect) {
            C924710a3u c924710a3u4 = this.n;
            if (c924710a3u4 != null) {
                c924710a3u4.LIZJ = false;
            }
            hi();
            return;
        }
        if (event instanceof C924770a40) {
            C924710a3u c924710a3u5 = this.n;
            if (c924710a3u5 != null) {
                c924710a3u5.LIZLLL = false;
            }
            Uh(((C924770a40) event).LIZ);
            return;
        }
        if (event instanceof C924750a3y) {
            C924710a3u c924710a3u6 = this.n;
            if (c924710a3u6 != null) {
                c924710a3u6.LIZLLL = true;
                c924710a3u6.LJ = Integer.valueOf(((C924750a3y) event).LIZ);
            }
            Sh(((C924750a3y) event).LIZ);
            return;
        }
        if (event instanceof C924780a41) {
            C924710a3u c924710a3u7 = this.n;
            if (c924710a3u7 != null) {
                c924710a3u7.LIZLLL = false;
            }
            Vh(((C924780a41) event).LIZ);
            return;
        }
        if (event instanceof C924760a3z) {
            C924710a3u c924710a3u8 = this.n;
            if (c924710a3u8 != null) {
                c924710a3u8.LIZLLL = true;
                c924710a3u8.LJFF = Integer.valueOf(((C924760a3z) event).LIZ);
            }
            Th(((C924760a3z) event).LIZ);
            return;
        }
        if (event instanceof C924790a42) {
            Rh();
            return;
        }
        if (event instanceof C925820a5h) {
            Xh();
        } else if (event instanceof C924810a44) {
            ci();
        } else {
            if (!(event instanceof C925880a5n)) {
                return;
            }
            bi();
        }
    }

    public final IMessage Bh(int i, String str) {
        IWRDSMessageManager iWRDSMessageManager;
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (!(interfaceC920150ZwY instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) interfaceC920150ZwY) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(i, str);
    }

    public final IMessage Dh(String str, String str2) {
        IWRDSMessageManager iWRDSMessageManager;
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (!(interfaceC920150ZwY instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) interfaceC920150ZwY) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(str, str2);
    }

    public final void Ig(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (interfaceC920150ZwY != null) {
            interfaceC920150ZwY.addMessageListener(i, listener);
        }
    }

    public final void Jg(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (interfaceC920150ZwY != null) {
            interfaceC920150ZwY.addMessageListener(method, listener);
        }
    }

    public final void Lg(int i, OnMessageListener onMessageListener) {
        IWRDSMessageManager iWRDSMessageManager;
        if (onMessageListener == null) {
            return;
        }
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if ((interfaceC920150ZwY instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) interfaceC920150ZwY) != null) {
            iWRDSMessageManager.addWRDSMessageListener(i, onMessageListener);
        }
    }

    public final void oi(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (interfaceC920150ZwY != null) {
            interfaceC920150ZwY.removeMessageListener(i, listener);
        }
    }

    public final void pi(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (interfaceC920150ZwY != null) {
            interfaceC920150ZwY.removeMessageListener(method, listener);
        }
    }

    public final void qi(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (interfaceC920150ZwY != null) {
            interfaceC920150ZwY.removeWRDSListener(type, listener);
        }
    }

    public final void uh(String str, OnMessageListener onMessageListener) {
        IWRDSMessageManager iWRDSMessageManager;
        if (onMessageListener == null) {
            return;
        }
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if ((interfaceC920150ZwY instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) interfaceC920150ZwY) != null) {
            iWRDSMessageManager.addWRDSMessageListener(str, onMessageListener);
        }
    }

    public final void th(int i, OnMessageListener onMessageListener, String str) {
        IWRDSMessageManager iWRDSMessageManager;
        if (onMessageListener == null) {
            return;
        }
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if ((interfaceC920150ZwY instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) interfaceC920150ZwY) != null) {
            iWRDSMessageManager.addWRDSMessageListener(i, onMessageListener, str);
        }
    }

    public final void vh(String str, OnMessageListener onMessageListener, String str2) {
        IWRDSMessageManager iWRDSMessageManager;
        if (onMessageListener == null) {
            return;
        }
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if ((interfaceC920150ZwY instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) interfaceC920150ZwY) != null) {
            iWRDSMessageManager.addWRDSMessageListener(str, onMessageListener, str2);
        }
    }

    public final void Kg(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wrds wrapper addWRDSListener, type=");
        sb.append(type);
        sb.append(", mMessageManager=");
        sb.append(Eh().Z);
        sb.append(", sticky=");
        sb.append(z);
        ALogger.i(str, StringBuilderCache.release(sb));
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (interfaceC920150ZwY != null) {
            interfaceC920150ZwY.addWRDSListener(type, listener, z);
        }
    }

    public static void Mh(VHWidget vHWidget, Class className, InterfaceC942420aWT interfaceC942420aWT, int i) {
        InterfaceC942420aWT interfaceC942420aWT2 = interfaceC942420aWT;
        AbsMergeWidget absMergeWidget = null;
        if ((i & 2) != 0) {
            interfaceC942420aWT2 = null;
        }
        vHWidget.getClass();
        Intrinsics.checkNotNullParameter(className, "className");
        C916810ZrA c916810ZrAFh = vHWidget.Fh();
        String callWidgetTag = vHWidget.getMergeTag();
        c916810ZrAFh.getClass();
        Intrinsics.checkNotNullParameter(callWidgetTag, "callWidgetTag");
        Iterator<AbsMergeWidget> it = c916810ZrAFh.LIZ.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbsMergeWidget next = it.next();
            if (Intrinsics.areEqual(next.getClass(), className)) {
                absMergeWidget = next;
                break;
            }
        }
        AbsMergeWidget absMergeWidget2 = absMergeWidget;
        if (absMergeWidget2 != null && (absMergeWidget2 instanceof AbstractC916820ZrB)) {
            c916810ZrAFh.LIZIZ((AbstractC916820ZrB) absMergeWidget2, callWidgetTag, interfaceC942420aWT2, null, false);
        }
    }

    public static void si(VHWidget vHWidget, Class className, InterfaceC942420aWT interfaceC942420aWT, int i) {
        InterfaceC942420aWT interfaceC942420aWT2 = interfaceC942420aWT;
        AbsMergeWidget absMergeWidget = null;
        if ((i & 2) != 0) {
            interfaceC942420aWT2 = null;
        }
        vHWidget.getClass();
        Intrinsics.checkNotNullParameter(className, "className");
        C916810ZrA c916810ZrAFh = vHWidget.Fh();
        String callWidgetTag = vHWidget.getMergeTag();
        c916810ZrAFh.getClass();
        Intrinsics.checkNotNullParameter(callWidgetTag, "callWidgetTag");
        Iterator<AbsMergeWidget> it = c916810ZrAFh.LIZ.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbsMergeWidget next = it.next();
            if (Intrinsics.areEqual(next.getClass(), className)) {
                absMergeWidget = next;
                break;
            }
        }
        AbsMergeWidget absMergeWidget2 = absMergeWidget;
        if (absMergeWidget2 != null && (absMergeWidget2 instanceof AbstractC916820ZrB)) {
            c916810ZrAFh.LIZJ((AbstractC916820ZrB) absMergeWidget2, callWidgetTag, interfaceC942420aWT2, null, null);
        }
    }
}
