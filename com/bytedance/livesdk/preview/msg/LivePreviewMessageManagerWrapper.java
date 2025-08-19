package com.bytedance.livesdk.preview.msg;

import X.C1EWF;
import X.C925590a5K;
import X.C925950a5u;
import X.C925960a5v;
import X.C925970a5w;
import X.C925980a5x;
import X.C925990a5y;
import X.C926000a5z;
import X.InterfaceC920150ZwY;
import X.InterfaceC925580a5J;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.IPreviewMessageManager;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.xiaomi.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS125S0101000_22;
import kotlin.jvm.internal.ALambdaS147S1100000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePreviewMessageManagerWrapper implements InterfaceC920150ZwY, IWRDSMessageManager {
    public final Function0<Boolean> a;
    public final Room b;
    public final String c;
    public IPreviewMessageManager d;
    public Disposable e;
    public IPreviewMessageManager f;
    public final ArrayList<C925980a5x> g;
    public final ArrayList<C926000a5z> h;
    public final ArrayList<C925990a5y> i;
    public final ArrayList<C925970a5w> j;
    public final ArrayList<C925950a5u> k;
    public final ArrayList<C925960a5v> l;

    @Override // X.InterfaceC920150ZwY
    public final void LIZ() {
        IPreviewMessageManager iPreviewMessageManager = this.d;
        if (iPreviewMessageManager != null) {
            iPreviewMessageManager.LIZ();
        }
        IPreviewMessageManager iPreviewMessageManager2 = this.f;
        if (iPreviewMessageManager2 != null) {
            iPreviewMessageManager2.LIZ();
        }
    }

    @Override // X.InterfaceC920150ZwY
    public final IMessageManager LJIIL() {
        IPreviewMessageManager iPreviewMessageManager = this.d;
        if (iPreviewMessageManager != null) {
            return iPreviewMessageManager.getInnerMessageManager();
        }
        return null;
    }

    @Override // X.InterfaceC920150ZwY
    public final void LJFF() {
        IPreviewMessageManager iPreviewMessageManager = this.f;
        if (iPreviewMessageManager != null) {
            iPreviewMessageManager.release();
        }
        IPreviewMessageManager iPreviewMessageManager2 = this.f;
        if (iPreviewMessageManager2 != null) {
            iPreviewMessageManager2.LIZ();
        }
        this.f = null;
    }

    @Override // X.InterfaceC920150ZwY
    public final void onBind() {
        if (C925590a5K.LIZIZ(this.b) && new SettingKey<Boolean>() { // from class: X.080U
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            startMessage();
        }
    }

    @Override // X.InterfaceC920150ZwY
    public final void release() {
        LJI(BuildConfig.BUILD_TYPE);
        this.h.clear();
        this.g.clear();
        this.i.clear();
        this.k.clear();
        this.j.clear();
        this.l.clear();
        LJFF();
        IPreviewMessageManager iPreviewMessageManager = this.d;
        if (iPreviewMessageManager != null) {
            iPreviewMessageManager.release();
        }
    }

    @Override // X.InterfaceC920150ZwY
    public final void startMessage() {
        LJI("startMessage");
        if (this.a.invoke().booleanValue()) {
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if (iPreviewMessageManager != null) {
                iPreviewMessageManager.startMessage();
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (iPreviewMessageManager2 != null) {
                iPreviewMessageManager2.startMessage();
            }
        }
    }

    @Override // X.InterfaceC920150ZwY
    public final void LIZIZ(long j) {
        if (this.a.invoke().booleanValue() && j > 0) {
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if (iPreviewMessageManager != null) {
                iPreviewMessageManager.updateStreamDelay(j);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (iPreviewMessageManager2 != null) {
                iPreviewMessageManager2.updateStreamDelay(j);
            }
        }
    }

    public final void LJI(String str) {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("messageManager disposeStopDisposable");
        sb.append(str);
        C1EWF.LIZIZ(4, "PreviewMergeInteract", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC920150ZwY
    public final void stopMessage(boolean z) {
        if (C925590a5K.LIZIZ(this.b) && !z) {
            if (this.e != null) {
                return;
            }
            Long value = new SettingKey<Long>() { // from class: X.04TS
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            this.e = Observable.timer(value.longValue(), TimeUnit.SECONDS).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 277), com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(130), com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE));
            return;
        }
        LJI("stopMessage");
        if (this.a.invoke().booleanValue()) {
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if (iPreviewMessageManager != null) {
                iPreviewMessageManager.LIZIZ();
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (iPreviewMessageManager2 != null) {
                iPreviewMessageManager2.LIZIZ();
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(int i) {
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        IWRDSMessageManager iWRDSMessageManager3;
        if (!this.a.invoke().booleanValue()) {
            return null;
        }
        IPreviewMessageManager iPreviewMessageManager = this.f;
        if ((iPreviewMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iPreviewMessageManager) != null && iWRDSMessageManager2.getNewestWRDSMessage(i) != null) {
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (!(iPreviewMessageManager2 instanceof IWRDSMessageManager) || (iWRDSMessageManager3 = (IWRDSMessageManager) iPreviewMessageManager2) == null) {
                return null;
            }
            return iWRDSMessageManager3.getNewestWRDSMessage(i);
        }
        IPreviewMessageManager iPreviewMessageManager3 = this.d;
        if (!(iPreviewMessageManager3 instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) iPreviewMessageManager3) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(i);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(String str) {
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        IWRDSMessageManager iWRDSMessageManager3;
        if (!this.a.invoke().booleanValue()) {
            return null;
        }
        IPreviewMessageManager iPreviewMessageManager = this.f;
        if ((iPreviewMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iPreviewMessageManager) != null && iWRDSMessageManager2.getNewestWRDSMessage(str) != null) {
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (!(iPreviewMessageManager2 instanceof IWRDSMessageManager) || (iWRDSMessageManager3 = (IWRDSMessageManager) iPreviewMessageManager2) == null) {
                return null;
            }
            return iWRDSMessageManager3.getNewestWRDSMessage(str);
        }
        IPreviewMessageManager iPreviewMessageManager3 = this.d;
        if (!(iPreviewMessageManager3 instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) iPreviewMessageManager3) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(str);
    }

    public LivePreviewMessageManagerWrapper(Room room, Function0 onStateAction) {
        Intrinsics.checkNotNullParameter(onStateAction, "onStateAction");
        this.a = onStateAction;
        this.b = room;
        this.c = "LivePreviewMessageManagerWrapper";
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.i = new ArrayList<>();
        this.j = new ArrayList<>();
        this.k = new ArrayList<>();
        this.l = new ArrayList<>();
    }

    public static void LJII(List list, Function1 predicate) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            if (((Boolean) predicate.invoke(it.next())).booleanValue()) {
                it.remove();
            }
        }
    }

    @Override // X.InterfaceC920150ZwY
    public final void LIZJ(int i, IStreamMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.invoke().booleanValue()) {
            this.i.add(new C925990a5y(i, listener));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if (iPreviewMessageManager != null) {
                iPreviewMessageManager.addMessageListener(i, listener);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (iPreviewMessageManager2 != null) {
                iPreviewMessageManager2.addMessageListener(i, listener);
            }
        }
    }

    @Override // X.InterfaceC920150ZwY
    public final void LJ(int i, IStreamMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.invoke().booleanValue()) {
            LJII(this.i, new ALambdaS125S0101000_22(listener, i, 7));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if (iPreviewMessageManager != null) {
                iPreviewMessageManager.removeMessageListener(i, listener);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (iPreviewMessageManager2 != null) {
                iPreviewMessageManager2.removeMessageListener(i, listener);
            }
        }
    }

    @Override // X.InterfaceC920150ZwY
    public final void addMessageListener(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.invoke().booleanValue()) {
            this.g.add(new C925980a5x(i, listener));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if (iPreviewMessageManager != null) {
                iPreviewMessageManager.addMessageListener(i, listener);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (iPreviewMessageManager2 != null) {
                iPreviewMessageManager2.addMessageListener(i, listener);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(String str, String str2) {
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        IWRDSMessageManager iWRDSMessageManager3;
        if (!this.a.invoke().booleanValue()) {
            return null;
        }
        IPreviewMessageManager iPreviewMessageManager = this.f;
        if ((iPreviewMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iPreviewMessageManager) != null && iWRDSMessageManager2.getNewestWRDSMessage(str, str2) != null) {
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (!(iPreviewMessageManager2 instanceof IWRDSMessageManager) || (iWRDSMessageManager3 = (IWRDSMessageManager) iPreviewMessageManager2) == null) {
                return null;
            }
            return iWRDSMessageManager3.getNewestWRDSMessage(str, str2);
        }
        IPreviewMessageManager iPreviewMessageManager3 = this.d;
        if (!(iPreviewMessageManager3 instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) iPreviewMessageManager3) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(str, str2);
    }

    @Override // X.InterfaceC920150ZwY
    public final void removeMessageListener(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.invoke().booleanValue()) {
            LJII(this.h, new ALambdaS147S1100000_22(method, listener, 11));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if (iPreviewMessageManager != null) {
                iPreviewMessageManager.removeMessageListener(method, listener);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (iPreviewMessageManager2 != null) {
                iPreviewMessageManager2.removeMessageListener(method, listener);
            }
        }
    }

    @Override // X.InterfaceC920150ZwY
    public final void removeWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.invoke().booleanValue()) {
            LJII(this.j, new ALambdaS495S0200000_22(type, listener, 58));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if (iPreviewMessageManager != null) {
                iPreviewMessageManager.removeWRDSListener(type, listener);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.d;
            if (iPreviewMessageManager2 != null) {
                iPreviewMessageManager2.removeWRDSListener(type, listener);
            }
        }
    }

    @Override // X.InterfaceC920150ZwY
    public final void addMessageListener(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.invoke().booleanValue()) {
            this.h.add(new C926000a5z(method, listener));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if (iPreviewMessageManager != null) {
                iPreviewMessageManager.addMessageListener(method, listener);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (iPreviewMessageManager2 != null) {
                iPreviewMessageManager2.addMessageListener(method, listener);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener) {
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        if (onMessageListener != null && this.a.invoke().booleanValue()) {
            this.k.add(new C925950a5u(i, onMessageListener));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if ((iPreviewMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iPreviewMessageManager) != null) {
                iWRDSMessageManager2.addWRDSMessageListener(i, onMessageListener);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if ((iPreviewMessageManager2 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iPreviewMessageManager2) != null) {
                iWRDSMessageManager.addWRDSMessageListener(i, onMessageListener);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(int i, String str) {
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        IWRDSMessageManager iWRDSMessageManager3;
        if (!this.a.invoke().booleanValue()) {
            return null;
        }
        IPreviewMessageManager iPreviewMessageManager = this.f;
        if ((iPreviewMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iPreviewMessageManager) != null && iWRDSMessageManager2.getNewestWRDSMessage(i, str) != null) {
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (!(iPreviewMessageManager2 instanceof IWRDSMessageManager) || (iWRDSMessageManager3 = (IWRDSMessageManager) iPreviewMessageManager2) == null) {
                return null;
            }
            return iWRDSMessageManager3.getNewestWRDSMessage(i, str);
        }
        IPreviewMessageManager iPreviewMessageManager3 = this.d;
        if (!(iPreviewMessageManager3 instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) iPreviewMessageManager3) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(i, str);
    }

    @Override // X.InterfaceC920150ZwY
    public final void removeMessageListener(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.invoke().booleanValue()) {
            LJII(this.g, new ALambdaS125S0101000_22(listener, i, 6));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if (iPreviewMessageManager != null) {
                iPreviewMessageManager.removeMessageListener(i, listener);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (iPreviewMessageManager2 != null) {
                iPreviewMessageManager2.removeMessageListener(i, listener);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener) {
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        if (onMessageListener != null && this.a.invoke().booleanValue()) {
            this.l.add(new C925960a5v(str, onMessageListener, null));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if ((iPreviewMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iPreviewMessageManager) != null) {
                iWRDSMessageManager2.addWRDSMessageListener(str, onMessageListener);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if ((iPreviewMessageManager2 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iPreviewMessageManager2) != null) {
                iWRDSMessageManager.addWRDSMessageListener(str, onMessageListener);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener, String str2) {
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        if (onMessageListener != null && this.a.invoke().booleanValue()) {
            this.l.add(new C925960a5v(str, onMessageListener, str2));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if ((iPreviewMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iPreviewMessageManager) != null) {
                iWRDSMessageManager2.addWRDSMessageListener(str, onMessageListener, str2);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if ((iPreviewMessageManager2 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iPreviewMessageManager2) != null) {
                iWRDSMessageManager.addWRDSMessageListener(str, onMessageListener, str2);
            }
        }
    }

    @Override // X.InterfaceC920150ZwY
    public final void addWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.invoke().booleanValue()) {
            String str = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrds wrapper addWRDSListener, type=");
            sb.append(type);
            sb.append(", mMessageManager=");
            sb.append(this.d);
            sb.append(", sticky=");
            sb.append(z);
            C1EWF.LIZIZ(4, str, StringBuilderCache.release(sb));
            this.j.add(new C925970a5w(type, listener, z));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if (iPreviewMessageManager != null) {
                iPreviewMessageManager.addWRDSListener(type, listener, z);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if (iPreviewMessageManager2 != null) {
                iPreviewMessageManager2.addWRDSListener(type, listener, z);
            }
        }
    }

    @Override // X.InterfaceC920150ZwY
    public final void LIZLLL(long j, Context context, Map extraParams) {
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        if (this.a.invoke().booleanValue()) {
            LJFF();
            Lazy lazy = ServiceCache.LIZ;
            this.f = ((InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class)).createPreviewMessageManager(context, j, extraParams);
            Iterator<C925980a5x> it = this.g.iterator();
            while (it.hasNext()) {
                C925980a5x next = it.next();
                IPreviewMessageManager iPreviewMessageManager = this.f;
                if (iPreviewMessageManager != null) {
                    iPreviewMessageManager.addMessageListener(next.LIZ, next.LIZIZ);
                }
            }
            Iterator<C926000a5z> it2 = this.h.iterator();
            while (it2.hasNext()) {
                C926000a5z next2 = it2.next();
                IPreviewMessageManager iPreviewMessageManager2 = this.f;
                if (iPreviewMessageManager2 != null) {
                    iPreviewMessageManager2.addMessageListener(next2.LIZ, next2.LIZIZ);
                }
            }
            Iterator<C925990a5y> it3 = this.i.iterator();
            while (it3.hasNext()) {
                C925990a5y next3 = it3.next();
                IPreviewMessageManager iPreviewMessageManager3 = this.f;
                if (iPreviewMessageManager3 != null) {
                    iPreviewMessageManager3.addMessageListener(next3.LIZ, next3.LIZIZ);
                }
            }
            Iterator<C925950a5u> it4 = this.k.iterator();
            while (it4.hasNext()) {
                C925950a5u next4 = it4.next();
                IPreviewMessageManager iPreviewMessageManager4 = this.f;
                if ((iPreviewMessageManager4 instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iPreviewMessageManager4) != null) {
                    iWRDSMessageManager2.addWRDSMessageListener(next4.LIZ, next4.LIZIZ, next4.LIZJ);
                }
            }
            Iterator<C925960a5v> it5 = this.l.iterator();
            while (it5.hasNext()) {
                C925960a5v next5 = it5.next();
                IPreviewMessageManager iPreviewMessageManager5 = this.f;
                if ((iPreviewMessageManager5 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iPreviewMessageManager5) != null) {
                    iWRDSMessageManager.addWRDSMessageListener(next5.LIZ, next5.LIZIZ, next5.LIZJ);
                }
            }
            Iterator<C925970a5w> it6 = this.j.iterator();
            while (it6.hasNext()) {
                C925970a5w next6 = it6.next();
                IPreviewMessageManager iPreviewMessageManager6 = this.f;
                if (iPreviewMessageManager6 != null) {
                    iPreviewMessageManager6.addWRDSListener(next6.LIZ, next6.LIZIZ, false);
                }
            }
            IPreviewMessageManager iPreviewMessageManager7 = this.f;
            if (iPreviewMessageManager7 != null) {
                iPreviewMessageManager7.startMessage();
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener, String str) {
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        if (onMessageListener != null && this.a.invoke().booleanValue()) {
            LJII(this.k, new ALambdaS125S0101000_22(i, onMessageListener, 5));
            IPreviewMessageManager iPreviewMessageManager = this.d;
            if ((iPreviewMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iPreviewMessageManager) != null) {
                iWRDSMessageManager2.addWRDSMessageListener(i, onMessageListener, str);
            }
            IPreviewMessageManager iPreviewMessageManager2 = this.f;
            if ((iPreviewMessageManager2 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iPreviewMessageManager2) != null) {
                iWRDSMessageManager.addWRDSMessageListener(i, onMessageListener, str);
            }
        }
    }
}
