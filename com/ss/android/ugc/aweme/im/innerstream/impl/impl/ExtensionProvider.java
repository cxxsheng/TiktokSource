package com.ss.android.ugc.aweme.im.innerstream.impl.impl;

import X.C1731570v3I;
import X.C1731580v3J;
import X.C1731590v3K;
import X.C1731640v3P;
import X.C1731660v3R;
import X.C775680UOd;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.innerstream.api.IInnerStreamService;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.ExtDataExtension;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class ExtensionProvider implements IInnerStreamService {
    public static volatile ExtensionProvider LIZ;

    public static ExtensionProvider LJI() {
        if (LIZ == null) {
            synchronized (ExtensionProvider.class) {
                if (LIZ == null) {
                    LIZ = new ExtensionProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.api.IInnerStreamService
    public final void LIZIZ(DetailFeedRouter detailFeedRouter) {
        Intrinsics.checkNotNullParameter(detailFeedRouter, "detailFeedRouter");
        if (!C775680UOd.LIZIZ) {
            return;
        }
        detailFeedRouter.dataExtension(ExtDataExtension.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.api.IInnerStreamService
    public final C1731640v3P LIZ(Message curMsg, boolean z) {
        Intrinsics.checkNotNullParameter(curMsg, "curMsg");
        return new C1731640v3P(curMsg, z);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0v3R] */
    @Override // com.ss.android.ugc.aweme.im.innerstream.api.IInnerStreamService
    public final C1731660v3R LJFF(final int i, final Message curMsg) {
        Intrinsics.checkNotNullParameter(curMsg, "curMsg");
        return new IIMAwemeIdProvider(curMsg, i) { // from class: X.0v3R
            public final Message a;
            public final int b;
            public InterfaceC1731670v3S c;
            public final C2264421DdN d;

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void LIZJ(String aid) {
                Intrinsics.checkNotNullParameter(aid, "aid");
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final List<Message> LJI() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void LJIIIIZZ() {
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final boolean LJIIJJI() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void LJIILL(int i2, Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void LLIIIZ(Aweme aweme) {
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void deleteItem(String aid) {
                Intrinsics.checkNotNullParameter(aid, "aid");
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final Message LJFF() {
                return this.a;
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final C2264421DdN LJIIIZ() {
                return this.d;
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final Long getCurrentShowIndex() {
                return Long.valueOf(this.a.getIndex());
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void unregister() {
                this.c = null;
                C1720350ulC.LIZ = "";
                C1866710yZG.onEventV3("chat_video_leave");
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void refresh() {
                Message message = this.a;
                String uuid = message.getUuid();
                Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                C1731730v3Y c1731730v3Y = new C1731730v3Y(uuid, message.getIndex(), false, message.getMsgType() + 10000, null, null, null, false, null, Long.valueOf(message.getOrderIndex()), this.b, 752);
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1731730v3Y);
                c1731730v3Y.LJIIIIZZ = false;
                C2264421DdN c2264421DdN = new C2264421DdN(listListOf, new ArrayList(), listListOf, false, SetsKt__SetsJVMKt.setOf(0));
                InterfaceC1731670v3S interfaceC1731670v3S = this.c;
                if (interfaceC1731670v3S != null) {
                    interfaceC1731670v3S.onIMRefreshResult(c2264421DdN);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void LIZIZ(long j) {
                LJIILIIL(String.valueOf(j));
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final Message LJIIJ(String uuid) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void LIZ(long j) {
                InterfaceC1731670v3S interfaceC1731670v3S = this.c;
                if (interfaceC1731670v3S != null) {
                    interfaceC1731670v3S.onIMLoadNewerResult(this.d);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void LJII(long j) {
                InterfaceC1731670v3S interfaceC1731670v3S = this.c;
                if (interfaceC1731670v3S != null) {
                    interfaceC1731670v3S.onIMLoadOlderResult(this.d);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final Message LJIILIIL(String msgIndex) {
                Intrinsics.checkNotNullParameter(msgIndex, "msgIndex");
                if (Intrinsics.areEqual(msgIndex, String.valueOf(this.a.getIndex()))) {
                    return this.a;
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final Message LJIILJJIL(String uuid) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                if (Intrinsics.areEqual(uuid, this.a.getUuid())) {
                    return this.a;
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void LJ(InterfaceC1731670v3S callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.c = callback;
                String conversationId = this.a.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                C1731680v3T.LIZIZ(conversationId, true);
                C1720350ulC.LIZ(this.a);
                if (C775680UOd.LIZIZ) {
                    refresh();
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final Message LJIIL(Aweme aweme) {
                String aid;
                Long longOrNull;
                if (aweme == null) {
                    return null;
                }
                if (C1737140vCH.LIZJ(aweme)) {
                    aid = aweme.getRepostGroupId();
                } else {
                    aid = aweme.getAid();
                }
                if (aid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid)) != null) {
                    if (this.a.getIndex() == longOrNull.longValue()) {
                        IMLog iMLog = IMLog.LIZ;
                        return this.a;
                    }
                    if (Intrinsics.areEqual(C1729600v07.LJIIIIZZ(this.a), aweme.getAid())) {
                        IMLog iMLog2 = IMLog.LIZ;
                        return this.a;
                    }
                    IMLog iMLog3 = IMLog.LIZ;
                    return null;
                }
                IMLog iMLog4 = IMLog.LIZ;
                return null;
            }

            @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
            public final void LIZLLL(TextView textView, long j) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                textView.setVisibility(8);
            }

            {
                Intrinsics.checkNotNullParameter(curMsg, "curMsg");
                this.a = curMsg;
                this.b = i;
                this.d = new C2264421DdN(CollectionsKt__CollectionsKt.emptyList(), new ArrayList(), CollectionsKt__CollectionsKt.emptyList(), false, SetsKt__SetsKt.emptySet());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.api.IInnerStreamService
    public final void LIZJ(List list, Message message) {
        if (message != null && message.getIndex() == 0) {
            message.setIndex(message.getMsgId());
        }
        C1731590v3K.LIZ(list);
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.api.IInnerStreamService
    public final C1731580v3J LIZLLL(Message originMsg, Message startMessage, List originMessages, boolean z, boolean z2, int[] iArr) {
        Intrinsics.checkNotNullParameter(originMsg, "originMsg");
        Intrinsics.checkNotNullParameter(startMessage, "startMessage");
        Intrinsics.checkNotNullParameter(originMessages, "originMessages");
        return new C1731580v3J(originMsg, startMessage, originMessages, z, z2, iArr);
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.api.IInnerStreamService
    public final C1731570v3I LJ(FragmentActivity activity, String sessionId, Message startMessage, List originMessages, boolean z, boolean z2, int[] iArr) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(startMessage, "startMessage");
        Intrinsics.checkNotNullParameter(originMessages, "originMessages");
        return new C1731570v3I(activity, sessionId, startMessage, originMessages, z, z2, iArr);
    }
}
