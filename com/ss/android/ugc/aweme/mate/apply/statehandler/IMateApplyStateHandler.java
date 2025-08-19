package com.ss.android.ugc.aweme.mate.apply.statehandler;

import X.AnonymousClass1183;
import X.C194924117v;
import X.C194925117w;
import X.C194928117z;
import X.C378970Emi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.apply.MateApplyStatusEnum;
import com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public interface IMateApplyStateHandler {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Set<IMateApplyStateHandler> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new IMateApplyStateHandler[]{new IMateApplyStateHandler() { // from class: X.117y
            public final int LIZIZ;
            public final C194928117z LIZJ;

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final int getStatus() {
                return this.LIZIZ;
            }

            {
                int value = MateApplyStatusEnum.MATE_APPLY_ADDED_FIRST.getValue();
                this.LIZIZ = value;
                this.LIZJ = new C194928117z(IMateApplyStateHandlerKt.LIZ(value), false, 8388629, R.color.__res_0x7f060198, null, false, null);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZIZ(C194925117w param) {
                Intrinsics.checkNotNullParameter(param, "param");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AddedFirstHandler.onCellShow called with param: ");
                sb.append(param);
                RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
                IMateApplyStateHandlerKt.LIZIZ(param);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZJ(C194924117v param) {
                Intrinsics.checkNotNullParameter(param, "param");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AddedFirstHandler.onClickRightBtn called with param: ");
                sb.append(param);
                RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
                IMateApplyStateHandlerKt.LIZIZ.invoke(param);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final C194928117z LIZ(C378970Emi mateApplyInfo) {
                Intrinsics.checkNotNullParameter(mateApplyInfo, "mateApplyInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AddedFirstHandler.getRightAreaUIState called with mateApplyInfo: ");
                sb.append(mateApplyInfo);
                RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
                if (mateApplyInfo.LJIIIZ()) {
                    return (C194928117z) IMateApplyStateHandlerKt.LIZ.getValue();
                }
                return this.LIZJ;
            }
        }, new IMateApplyStateHandler() { // from class: X.1182
            public final int LIZIZ;
            public final C194928117z LIZJ;

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final int getStatus() {
                return this.LIZIZ;
            }

            {
                int value = MateApplyStatusEnum.MATE_APPLY_CHECKING.getValue();
                this.LIZIZ = value;
                this.LIZJ = new C194928117z(IMateApplyStateHandlerKt.LIZ(value), false, 8388629, R.color.__res_0x7f060198, null, false, null);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZIZ(C194925117w c194925117w) {
                AnonymousClass1185.LIZ(this, c194925117w);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZJ(C194924117v c194924117v) {
                AnonymousClass1185.LIZIZ(this, c194924117v);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final C194928117z LIZ(C378970Emi mateApplyInfo) {
                Intrinsics.checkNotNullParameter(mateApplyInfo, "mateApplyInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CheckingHandler.getRightAreaUIState called with mateApplyInfo: ");
                sb.append(mateApplyInfo);
                RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
                return this.LIZJ;
            }
        }, new IMateApplyStateHandler() { // from class: X.1180
            public final int LIZIZ;
            public final C194928117z LIZJ;

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final int getStatus() {
                return this.LIZIZ;
            }

            {
                int value = MateApplyStatusEnum.MATE_APPLY_ADD_EXPIRED.getValue();
                this.LIZIZ = value;
                this.LIZJ = new C194928117z(IMateApplyStateHandlerKt.LIZ(value), false, 8388629, R.color.__res_0x7f060198, null, false, null);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZIZ(C194925117w c194925117w) {
                AnonymousClass1185.LIZ(this, c194925117w);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZJ(C194924117v c194924117v) {
                AnonymousClass1185.LIZIZ(this, c194924117v);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final C194928117z LIZ(C378970Emi mateApplyInfo) {
                Intrinsics.checkNotNullParameter(mateApplyInfo, "mateApplyInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AddExpiredHandler.getRightAreaUIState called with mateApplyInfo: ");
                sb.append(mateApplyInfo);
                RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
                return this.LIZJ;
            }
        }, new IMateApplyStateHandler() { // from class: X.117x
            public final int LIZIZ;
            public final C194928117z LIZJ;

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final int getStatus() {
                return this.LIZIZ;
            }

            {
                int value = MateApplyStatusEnum.MATE_APPLY_ADDED_AGREED.getValue();
                this.LIZIZ = value;
                this.LIZJ = new C194928117z(IMateApplyStateHandlerKt.LIZ(value), false, 8388629, R.color.__res_0x7f060198, null, false, null);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZIZ(C194925117w param) {
                Intrinsics.checkNotNullParameter(param, "param");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AddedAgreedHandler.onCellShow called with param: ");
                sb.append(param);
                RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
                IMateApplyStateHandlerKt.LIZIZ(param);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZJ(C194924117v param) {
                Intrinsics.checkNotNullParameter(param, "param");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AddedAgreedHandler.onClickRightBtn called with param: ");
                sb.append(param);
                RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
                IMateApplyStateHandlerKt.LIZIZ.invoke(param);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final C194928117z LIZ(C378970Emi mateApplyInfo) {
                Intrinsics.checkNotNullParameter(mateApplyInfo, "mateApplyInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AddedAgreedHandler.getRightAreaUIState called with mateApplyInfo: ");
                sb.append(mateApplyInfo);
                RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
                if (mateApplyInfo.LJIIIZ()) {
                    return (C194928117z) IMateApplyStateHandlerKt.LIZ.getValue();
                }
                return this.LIZJ;
            }
        }, new NeedCheckHandler(), new IMateApplyStateHandler() { // from class: X.1181
            public final int LIZIZ;
            public final C194928117z LIZJ;

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final int getStatus() {
                return this.LIZIZ;
            }

            {
                int value = MateApplyStatusEnum.MATE_APPLY_ADDED_EXPIRED.getValue();
                this.LIZIZ = value;
                this.LIZJ = new C194928117z(IMateApplyStateHandlerKt.LIZ(value), false, 8388629, R.color.__res_0x7f060198, null, false, null);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZIZ(C194925117w c194925117w) {
                AnonymousClass1185.LIZ(this, c194925117w);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZJ(C194924117v c194924117v) {
                AnonymousClass1185.LIZIZ(this, c194924117v);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final C194928117z LIZ(C378970Emi mateApplyInfo) {
                Intrinsics.checkNotNullParameter(mateApplyInfo, "mateApplyInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AddedExpiredHandler.getRightAreaUIState called with mateApplyInfo: ");
                sb.append(mateApplyInfo);
                RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
                return this.LIZJ;
            }
        }});
        public static final Lazy<AnonymousClass1183> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(419));
    }

    C194928117z LIZ(C378970Emi c378970Emi);

    void LIZIZ(C194925117w c194925117w);

    void LIZJ(C194924117v c194924117v);

    int getStatus();
}
