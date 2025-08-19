package com.ss.android.ugc.aweme.ml.video.channel.model;

import X.C13KR;
import X.C1686720tsx;
import X.C1687780tuf;
import X.C1687790tug;
import X.C2384221IEv;
import X.C2384231IEw;
import X.InterfaceC942300aWH;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLChannelStaticCardModel implements C2Model, C13KR, InterfaceC942300aWH {
    public final Aweme a;
    public int b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;

    @Override // X.C13KR
    public final UrlModel LIZ() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MLChannelStaticCardModel)) {
            return false;
        }
        MLChannelStaticCardModel mLChannelStaticCardModel = (MLChannelStaticCardModel) obj;
        return Intrinsics.areEqual(this.a, mLChannelStaticCardModel.a) && this.b == mLChannelStaticCardModel.b && this.c == mLChannelStaticCardModel.c && this.d == mLChannelStaticCardModel.d;
    }

    public final int hashCode() {
        Aweme aweme = this.a;
        return ((((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.b) * 31) + (this.c ? 1231 : 1237)) * 31) + (this.d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLChannelStaticCardModel(aweme=");
        sb.append(this.a);
        sb.append(", currentProgress=");
        sb.append(this.b);
        sb.append(", isDeleted=");
        sb.append(this.c);
        sb.append(", isSelected=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC942300aWH
    public final Aweme getAweme() {
        return this.a;
    }

    @Override // X.C13KP
    public final String LJ() {
        String aid;
        Aweme aweme = this.a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // X.C13KR
    public final UrlModel LJIILIIL() {
        ChanFeedVideoStruct chanFeedVideoStruct;
        Aweme aweme = this.a;
        if (aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
            return chanFeedVideoStruct.smallCardUrl;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final C2FeedPayloads changePayload(C2Model customUIState) {
        Intrinsics.checkNotNullParameter(customUIState, "customUIState");
        if (customUIState instanceof MLChannelStaticCardModel) {
            C2384221IEv c2384221IEvLIZ = C2384231IEw.LIZ(this, customUIState);
            c2384221IEvLIZ.LIZ(new C1686720tsx[]{C1687790tug.LIZ}, AFLambdaS391S0000000_33.get$arr$(192));
            c2384221IEvLIZ.LIZ(new C1686720tsx[]{C1687780tuf.LIZ}, AFLambdaS391S0000000_33.get$arr$(193));
            c2384221IEvLIZ.LIZ(new C1686720tsx[]{new C1686720tsx() { // from class: X.0tuh
            }}, AFLambdaS391S0000000_33.get$arr$(194));
            return c2384221IEvLIZ.LIZJ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        if (!(c2Model instanceof MLChannelStaticCardModel) || !(c2Model2 instanceof MLChannelStaticCardModel)) {
            return false;
        }
        MLChannelStaticCardModel mLChannelStaticCardModel = (MLChannelStaticCardModel) c2Model;
        MLChannelStaticCardModel mLChannelStaticCardModel2 = (MLChannelStaticCardModel) c2Model2;
        if (mLChannelStaticCardModel.b != mLChannelStaticCardModel2.b || mLChannelStaticCardModel.c != mLChannelStaticCardModel2.c || mLChannelStaticCardModel.d != mLChannelStaticCardModel2.d) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        String aid;
        if ((c2Model instanceof MLChannelStaticCardModel) && (c2Model2 instanceof MLChannelStaticCardModel)) {
            Aweme aweme = ((MLChannelStaticCardModel) c2Model).a;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = ((MLChannelStaticCardModel) c2Model2).a;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            return Intrinsics.areEqual(aid, aid2);
        }
        return false;
    }

    public /* synthetic */ MLChannelStaticCardModel(Aweme aweme, int i, int i2) {
        this((i2 & 2) != 0 ? 0 : i, aweme, false, false);
    }

    public MLChannelStaticCardModel(int i, Aweme aweme, boolean z, boolean z2) {
        this.a = aweme;
        this.b = i;
        this.c = z;
        this.d = z2;
    }

    public static MLChannelStaticCardModel LIZIZ(MLChannelStaticCardModel mLChannelStaticCardModel, int i, boolean z, int i2) {
        Aweme aweme;
        boolean z2;
        if ((i2 & 1) != 0) {
            aweme = mLChannelStaticCardModel.a;
        } else {
            aweme = null;
        }
        if ((i2 & 2) != 0) {
            i = mLChannelStaticCardModel.b;
        }
        if ((i2 & 4) != 0) {
            z = mLChannelStaticCardModel.c;
        }
        if ((i2 & 8) != 0) {
            z2 = mLChannelStaticCardModel.d;
        } else {
            z2 = false;
        }
        mLChannelStaticCardModel.getClass();
        return new MLChannelStaticCardModel(i, aweme, z, z2);
    }
}
