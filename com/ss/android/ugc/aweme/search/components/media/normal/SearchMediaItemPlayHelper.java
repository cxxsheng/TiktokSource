package com.ss.android.ugc.aweme.search.components.media.normal;

import X.C873320Y7r;
import X.InterfaceC872110Y3a;
import X.InterfaceC873370Y7w;
import X.InterfaceC873380Y7x;
import X.InterfaceC873680Y9b;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMediaItemPlayHelper implements WeakHandler.IHandler, InterfaceC872110Y3a {
    public final InterfaceC873680Y9b a;
    public final InterfaceC873370Y7w b;
    public boolean c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 924));
    public InterfaceC873380Y7x e;

    public final WeakHandler LIZ() {
        return (WeakHandler) this.d.getValue();
    }

    @Override // X.InterfaceC872110Y3a
    public final void onDestroy() {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            iHashCode = interfaceC873680Y9b.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("} onDestroy");
        StringBuilderCache.release(sb);
        QmiHandler.removeCallbacksAndMessages2(LIZ(), null);
        QmiHandler.removeMessages2(LIZ(), 16);
        InterfaceC873680Y9b interfaceC873680Y9b2 = this.a;
        if (interfaceC873680Y9b2 != null) {
            interfaceC873680Y9b2.releaseMedia();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        int iHashCode;
        String nickname;
        InterfaceC873680Y9b interfaceC873680Y9b;
        Aweme aweme;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        InterfaceC873680Y9b interfaceC873680Y9b2 = this.a;
        if (interfaceC873680Y9b2 != null) {
            iHashCode = interfaceC873680Y9b2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("} contextPause  ");
        InterfaceC873370Y7w interfaceC873370Y7w = this.b;
        if (interfaceC873370Y7w != null && (aweme = interfaceC873370Y7w.getAweme()) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        QmiHandler.removeMessages2(LIZ(), 16);
        if (!this.c && (interfaceC873680Y9b = this.a) != null) {
            interfaceC873680Y9b.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        int iHashCode;
        String nickname;
        Aweme aweme;
        User author;
        long jUptimeMillis = SystemClock.uptimeMillis();
        QmiHandler.removeMessages2(LIZ(), 16);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            iHashCode = interfaceC873680Y9b.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("} pauseMedia  ");
        InterfaceC873370Y7w interfaceC873370Y7w = this.b;
        if (interfaceC873370Y7w != null && (aweme = interfaceC873370Y7w.getAweme()) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        InterfaceC873680Y9b interfaceC873680Y9b2 = this.a;
        if (interfaceC873680Y9b2 != null) {
            interfaceC873680Y9b2.LJIIIZ();
        }
        InterfaceC873380Y7x interfaceC873380Y7x = this.e;
        if (interfaceC873380Y7x != null) {
            interfaceC873380Y7x.Cy(TraceType.PAUSE_VIDEO, jUptimeMillis, SystemClock.uptimeMillis() - jUptimeMillis);
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJJLI() {
        String nickname;
        Aweme aweme;
        User author;
        int iHashCode = 0;
        if (this.c) {
            this.c = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            iHashCode = interfaceC873680Y9b.hashCode();
        }
        sb.append(iHashCode);
        sb.append("} contextResume  ");
        InterfaceC873370Y7w interfaceC873370Y7w = this.b;
        if (interfaceC873370Y7w != null && (aweme = interfaceC873370Y7w.getAweme()) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        InterfaceC873680Y9b interfaceC873680Y9b2 = this.a;
        if (interfaceC873680Y9b2 != null) {
            interfaceC873680Y9b2.LJJLI();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        Aweme aweme;
        int iHashCode;
        Aweme aweme2;
        User author;
        QmiHandler.removeMessages2(LIZ(), 16);
        Message message = new Message();
        message.what = 16;
        InterfaceC873370Y7w interfaceC873370Y7w = this.b;
        String nickname = null;
        if (interfaceC873370Y7w != null) {
            aweme = interfaceC873370Y7w.getAweme();
        } else {
            aweme = null;
        }
        message.obj = aweme;
        LIZ().sendMessageDelayed(message, j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            iHashCode = interfaceC873680Y9b.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("} playMedia delayed ");
        sb.append(j);
        sb.append("  ");
        InterfaceC873370Y7w interfaceC873370Y7w2 = this.b;
        if (interfaceC873370Y7w2 != null && (aweme2 = interfaceC873370Y7w2.getAweme()) != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Aweme aweme;
        User author;
        String aid;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String nickname = null;
        if (this.b != null) {
            if (msg.what == 16) {
                Object obj = msg.obj;
                if (obj instanceof Aweme) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                    String aid2 = ((Aweme) obj).getAid();
                    Aweme aweme2 = this.b.getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (!Intrinsics.areEqual(aid2, aid)) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('{');
            sb.append(this.a.hashCode());
            sb.append("} playMedia ");
            InterfaceC873370Y7w interfaceC873370Y7w = this.b;
            if (interfaceC873370Y7w != null && (aweme = interfaceC873370Y7w.getAweme()) != null && (author = aweme.getAuthor()) != null) {
                nickname = author.getNickname();
            }
            sb.append(nickname);
            StringBuilderCache.release(sb);
            long jUptimeMillis = SystemClock.uptimeMillis();
            interfaceC873680Y9b.LJJLIIIJLJLI();
            EventBusWrapper.post(new C873320Y7r());
            InterfaceC873380Y7x interfaceC873380Y7x = this.e;
            if (interfaceC873380Y7x != null) {
                interfaceC873380Y7x.Cy(TraceType.PLAY_VIDEO, jUptimeMillis, SystemClock.uptimeMillis() - jUptimeMillis);
            }
        }
    }

    public SearchMediaItemPlayHelper(InterfaceC873680Y9b interfaceC873680Y9b, InterfaceC873370Y7w interfaceC873370Y7w) {
        this.a = interfaceC873680Y9b;
        this.b = interfaceC873370Y7w;
    }
}
