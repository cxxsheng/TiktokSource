package com.bytedance.platform.aio.channel;

import X.AbstractC21135017gX;
import X.C21132717gA;
import X.C21133117gE;
import X.C21133617gJ;
import X.C21134217gP;
import X.C21134417gR;
import X.C21134517gS;
import X.C790290Usa;
import X.C958660awf;
import X.InterfaceC21132617g9;
import X.InterfaceC21133717gK;
import X.InterfaceC21134017gN;
import X.InterfaceC21135717ge;
import X.InterfaceC21136017gh;
import X.InterfaceC790310Usc;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.aio.Severity;
import com.bytedance.platform.aio.channel.AbstractChannelClient;
import com.bytedance.platform.aio.channel.js.model.BytesContentType;
import com.bytedance.revenue.platform.api.core.MapKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class AbstractChannelClient<T, R> {
    public final /* synthetic */ C21133117gE LIZ = new C21133117gE();
    public final String LIZIZ = "AbstractChannelClient";
    public final Map<String, AbstractChannelClient<T, R>.a> LIZJ = new LinkedHashMap();
    public int LIZLLL = 1;
    public InterfaceC21134017gN<T, R> LJ;
    public InterfaceC21136017gh LJFF;

    public void LIZ(String channelId) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
    }

    public abstract void LIZJ(List<? extends AbstractC21135017gX<? extends T>> list);

    public class a implements InterfaceC21132617g9<T, R> {
        public final /* synthetic */ C21133117gE LIZ;
        public final String LIZIZ;
        public final Function1<AbstractChannelClient<T, R>.a, Unit> LIZJ;
        public final String LIZLLL;
        public boolean LJ;
        public boolean LJFF;
        public InterfaceC21133717gK<R> LJI;
        public boolean LJII;
        public InterfaceC21135717ge LJIIIIZZ;
        public final List<AbstractC21135017gX<T>> LJIIIZ;
        public final /* synthetic */ AbstractChannelClient<T, R> LJIIJ;

        @Override // X.InterfaceC21132617g9
        public final String getChannelId() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC21132617g9
        public final void LIZIZ() {
            if (!this.LJ) {
                String str = this.LIZLLL;
                InterfaceC790310Usc.LIZ.getClass();
                InterfaceC790310Usc interfaceC790310Usc = C790290Usa.LIZIZ;
                Severity severity = Severity.DEBUG;
                if (interfaceC790310Usc.LIZIZ(severity, str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("closeRead: channel = ");
                    sb.append(this);
                    interfaceC790310Usc.LIZ(severity, str, StringBuilderCache.release(sb));
                }
                ((ArrayList) this.LJIIIZ).add(new C21134517gS(this.LIZIZ, true, false, 4));
                flush();
                LJI(true);
            }
        }

        @Override // X.InterfaceC21132617g9
        public final void LIZLLL() {
            if (!this.LJFF) {
                String str = this.LIZLLL;
                InterfaceC790310Usc.LIZ.getClass();
                InterfaceC790310Usc interfaceC790310Usc = C790290Usa.LIZIZ;
                Severity severity = Severity.DEBUG;
                if (interfaceC790310Usc.LIZIZ(severity, str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("closeWrite: channel = ");
                    sb.append(this);
                    interfaceC790310Usc.LIZ(severity, str, StringBuilderCache.release(sb));
                }
                ((ArrayList) this.LJIIIZ).add(new C21134517gS(this.LIZIZ, false, true, 2));
                flush();
                LJII(true);
            }
        }

        @Override // X.InterfaceC21132617g9
        public final void flush() {
            if (((ArrayList) this.LJIIIZ).isEmpty()) {
                return;
            }
            this.LJIIJ.LIZJ(this.LJIIIZ);
            String str = this.LIZLLL;
            InterfaceC790310Usc.LIZ.getClass();
            InterfaceC790310Usc interfaceC790310Usc = C790290Usa.LIZIZ;
            Severity severity = Severity.DEBUG;
            if (interfaceC790310Usc.LIZIZ(severity, str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("write buffer flushed, channel = ");
                sb.append(this);
                interfaceC790310Usc.LIZ(severity, str, StringBuilderCache.release(sb));
            }
            ((ArrayList) this.LJIIIZ).clear();
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Channel(id = ");
            sb.append(this.LIZIZ);
            sb.append(", tag = ");
            sb.append(this.LIZ.LIZ);
            sb.append(", readClosed = ");
            sb.append(this.LJ);
            sb.append(", writeClosed = ");
            sb.append(this.LJFF);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // X.InterfaceC21132617g9
        public final void close() {
            if (this.LJ && this.LJFF) {
                return;
            }
            String str = this.LIZLLL;
            InterfaceC790310Usc.LIZ.getClass();
            InterfaceC790310Usc interfaceC790310Usc = C790290Usa.LIZIZ;
            Severity severity = Severity.DEBUG;
            if (interfaceC790310Usc.LIZIZ(severity, str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("close: channel = ");
                sb.append(this);
                interfaceC790310Usc.LIZ(severity, str, StringBuilderCache.release(sb));
            }
            ((ArrayList) this.LJIIIZ).add(new C21134517gS(this.LIZIZ, true, true));
            flush();
            LJI(true);
            LJII(true);
        }

        @Override // X.InterfaceC21132617g9
        public final void LIZ(C21132717gA c21132717gA) {
            if (this.LJII) {
                c21132717gA.LIZ("internal_error", "reader missed something", MapsKt__MapsKt.emptyMap());
            }
            if (this.LJ) {
                return;
            }
            this.LJI = c21132717gA;
            String str = this.LIZLLL;
            InterfaceC790310Usc.LIZ.getClass();
            InterfaceC790310Usc interfaceC790310Usc = C790290Usa.LIZIZ;
            Severity severity = Severity.DEBUG;
            if (interfaceC790310Usc.LIZIZ(severity, str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setReader: reader = ");
                sb.append(c21132717gA);
                sb.append(", channel = ");
                sb.append(this);
                interfaceC790310Usc.LIZ(severity, str, StringBuilderCache.release(sb));
            }
        }

        public final void LJI(boolean z) {
            if (!this.LJ) {
                String str = this.LIZLLL;
                InterfaceC790310Usc.LIZ.getClass();
                InterfaceC790310Usc interfaceC790310Usc = C790290Usa.LIZIZ;
                Severity severity = Severity.DEBUG;
                if (interfaceC790310Usc.LIZIZ(severity, str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("local read closed, channel = ");
                    sb.append(this.LIZIZ);
                    sb.append(", channel = ");
                    sb.append(this);
                    interfaceC790310Usc.LIZ(severity, str, StringBuilderCache.release(sb));
                }
                this.LJ = true;
                InterfaceC21133717gK<R> interfaceC21133717gK = this.LJI;
                if (interfaceC21133717gK != null) {
                    interfaceC21133717gK.onClose();
                }
                this.LJI = null;
                LJFF(this, z, true, false, 4);
            }
            if (this.LJ && this.LJFF) {
                this.LJIIIIZZ = null;
            }
        }

        public final void LJII(boolean z) {
            if (!this.LJFF) {
                String str = this.LIZLLL;
                InterfaceC790310Usc.LIZ.getClass();
                InterfaceC790310Usc interfaceC790310Usc = C790290Usa.LIZIZ;
                Severity severity = Severity.DEBUG;
                if (interfaceC790310Usc.LIZIZ(severity, str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("local write closed, channel = ");
                    sb.append(this);
                    interfaceC790310Usc.LIZ(severity, str, StringBuilderCache.release(sb));
                }
                this.LJFF = true;
                ((ArrayList) this.LJIIIZ).clear();
                LJFF(this, z, false, true, 2);
            }
            if (this.LJ && this.LJFF) {
                this.LJIIIIZZ = null;
            }
        }

        @Override // X.InterfaceC21132617g9
        public final void LIZJ(T t2, BytesContentType contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            if (this.LJFF) {
                return;
            }
            ((ArrayList) this.LJIIIZ).add(new C21134217gP(this.LIZIZ, t2, contentType));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractChannelClient abstractChannelClient, String channelId, Function1<? super AbstractChannelClient<T, R>.a, Unit> onChannelClosed) {
            Intrinsics.checkNotNullParameter(channelId, "channelId");
            Intrinsics.checkNotNullParameter(onChannelClosed, "onChannelClosed");
            this.LJIIJ = abstractChannelClient;
            this.LIZ = new C21133117gE();
            this.LIZIZ = channelId;
            this.LIZJ = onChannelClosed;
            this.LIZLLL = "AbstractChannelImpl";
            this.LJIIIZ = new ArrayList();
        }

        @Override // X.InterfaceC21132617g9
        public final void LJ(String category, String message, Map<String, String> map, BytesContentType contentType) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            if (this.LJFF) {
                return;
            }
            String str = this.LIZIZ;
            if (map == null) {
                map = MapKt.kmpMapOf(new Pair[0]);
            }
            ((ArrayList) this.LJIIIZ).add(new C21134417gR(str, new C958660awf(category, message, map), contentType));
        }

        public static void LJFF(a aVar, boolean z, boolean z2, boolean z3, int i) {
            InterfaceC21135717ge interfaceC21135717ge;
            InterfaceC21135717ge interfaceC21135717ge2;
            if ((i & 2) != 0) {
                z2 = false;
            }
            if ((i & 4) != 0) {
                z3 = false;
            }
            if (z2 && (interfaceC21135717ge2 = aVar.LJIIIIZZ) != null) {
                interfaceC21135717ge2.LIZ(z);
            }
            if (z3 && (interfaceC21135717ge = aVar.LJIIIIZZ) != null) {
                interfaceC21135717ge.LIZIZ();
            }
            if (aVar.LJ && aVar.LJFF) {
                aVar.LIZJ.invoke(aVar);
            }
        }
    }

    public AbstractChannelClient() {
        C21133617gJ c21133617gJ = new InterfaceC21134017gN() { // from class: X.17gJ
            @Override // X.InterfaceC21134017gN
            public final void LIZ(String interfaceId, String methodId, AbstractChannelClient.a channel, BytesContentType preferredContentType) {
                Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
                Intrinsics.checkNotNullParameter(methodId, "methodId");
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(preferredContentType, "preferredContentType");
                channel.LJ("internal_error", "connectionHandler is not set", null, preferredContentType);
                channel.close();
            }
        };
        Intrinsics.checkNotNull(c21133617gJ, "null cannot be cast to non-null type com.bytedance.platform.aio.channel.IChannelClient.IConnectionHandler<T of com.bytedance.platform.aio.channel.AbstractChannelClient.DefaultConnectionHandler.cast, R of com.bytedance.platform.aio.channel.AbstractChannelClient.DefaultConnectionHandler.cast>");
        this.LJ = c21133617gJ;
    }

    public final AbstractChannelClient<T, R>.a LIZIZ(String channelId) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        AbstractChannelClient<T, R>.a aVar = new a(this, channelId, new AbstractChannelClient$createChannel$channel$1(this));
        for (Object tag : this.LIZ.LIZ) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            C21133117gE c21133117gE = aVar.LIZ;
            c21133117gE.getClass();
            c21133117gE.LIZ.add(tag);
        }
        return aVar;
    }
}
