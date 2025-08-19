package com.ss.android.ugc.aweme.share;

import X.C818910Vxe;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.AwemeRiskModel;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AwemeACLStruct {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(589));

    public static final class ACLCommonStruct implements Serializable {
        public int code;
        public int showType = 2;
        public String toastMsg = "";
        public String extra = "";

        public final int getCode() {
            return this.code;
        }

        public final String getExtra() {
            return this.extra;
        }

        public final int getShowType() {
            return this.showType;
        }

        public final String getToastMsg() {
            return this.toastMsg;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code = ");
            sb.append(this.code);
            sb.append(", showType = ");
            sb.append(this.showType);
            sb.append(", toastMsg = ");
            sb.append(this.toastMsg);
            sb.append(" extra = ");
            sb.append(this.extra);
            return StringBuilderCache.release(sb);
        }

        public final void setCode(int i) {
            this.code = i;
        }

        public final void setShowType(int i) {
            this.showType = i;
        }

        public final void setExtra(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.extra = str;
        }

        public final void setToastMsg(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.toastMsg = str;
        }
    }

    /* loaded from: classes38.dex */
    public static final class ServerExtra implements Serializable {
        public Integer aa;
        public Boolean aac;
        public Integer aad;
        public Boolean aas;
        public Boolean ad;
        public Boolean ap;
        public Boolean arv;
        public Boolean arw;
        public Boolean asa;
        public Integer asd;
        public Boolean asr;
        public Integer avp;
        public Integer sd;
        public Boolean ss;

        public final Integer getAa() {
            return this.aa;
        }

        public final Boolean getAac() {
            return this.aac;
        }

        public final Integer getAad() {
            return this.aad;
        }

        public final Boolean getAas() {
            return this.aas;
        }

        public final Boolean getAd() {
            return this.ad;
        }

        public final Boolean getAp() {
            return this.ap;
        }

        public final Boolean getArv() {
            return this.arv;
        }

        public final Boolean getArw() {
            return this.arw;
        }

        public final Boolean getAsa() {
            return this.asa;
        }

        public final Integer getAsd() {
            return this.asd;
        }

        public final Boolean getAsr() {
            return this.asr;
        }

        public final Integer getAvp() {
            return this.avp;
        }

        public final Integer getSd() {
            return this.sd;
        }

        public final Boolean getSs() {
            return this.ss;
        }

        public ServerExtra() {
            Boolean bool = Boolean.FALSE;
            this.aas = bool;
            this.aad = 0;
            this.avp = 0;
            this.arw = bool;
            this.arv = bool;
            this.aa = 0;
            this.aac = Boolean.TRUE;
            this.asr = bool;
            this.sd = 0;
            this.ap = bool;
            this.asa = bool;
            this.asd = 0;
            this.ss = bool;
            this.ad = bool;
        }

        public final void setAa(Integer num) {
            this.aa = num;
        }

        public final void setAac(Boolean bool) {
            this.aac = bool;
        }

        public final void setAad(Integer num) {
            this.aad = num;
        }

        public final void setAas(Boolean bool) {
            this.aas = bool;
        }

        public final void setAd(Boolean bool) {
            this.ad = bool;
        }

        public final void setAp(Boolean bool) {
            this.ap = bool;
        }

        public final void setArv(Boolean bool) {
            this.arv = bool;
        }

        public final void setArw(Boolean bool) {
            this.arw = bool;
        }

        public final void setAsa(Boolean bool) {
            this.asa = bool;
        }

        public final void setAsd(Integer num) {
            this.asd = num;
        }

        public final void setAsr(Boolean bool) {
            this.asr = bool;
        }

        public final void setAvp(Integer num) {
            this.avp = num;
        }

        public final void setSd(Integer num) {
            this.sd = num;
        }

        public final void setSs(Boolean bool) {
            this.ss = bool;
        }

        public final ServerExtra buildServerExtraJson(Aweme aweme) {
            Boolean boolValueOf;
            Integer numValueOf;
            Integer numValueOf2;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            Integer cache;
            Boolean boolValueOf6;
            Integer numValueOf3;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            ServerExtra serverExtra = new ServerExtra();
            User author = aweme.getAuthor();
            Boolean bool = null;
            if (author != null) {
                boolValueOf = Boolean.valueOf(author.isSecret());
            } else {
                boolValueOf = null;
            }
            serverExtra.aas = boolValueOf;
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                numValueOf = Integer.valueOf(author2.getDownloadSetting());
            } else {
                numValueOf = null;
            }
            serverExtra.aad = numValueOf;
            VideoControl videoControl = aweme.getVideoControl();
            if (videoControl != null) {
                numValueOf2 = Integer.valueOf(videoControl.preventDownloadType);
            } else {
                numValueOf2 = null;
            }
            serverExtra.avp = numValueOf2;
            AwemeRiskModel awemeRiskModel = aweme.getAwemeRiskModel();
            if (awemeRiskModel != null) {
                boolValueOf2 = Boolean.valueOf(awemeRiskModel.isWarn());
            } else {
                boolValueOf2 = null;
            }
            serverExtra.arw = boolValueOf2;
            AwemeRiskModel awemeRiskModel2 = aweme.getAwemeRiskModel();
            if (awemeRiskModel2 != null) {
                boolValueOf3 = Boolean.valueOf(awemeRiskModel2.isVote());
            } else {
                boolValueOf3 = null;
            }
            serverExtra.arv = boolValueOf3;
            serverExtra.aa = Integer.valueOf(aweme.getAwemeType());
            AwemeControl awemeControl = aweme.getAwemeControl();
            if (awemeControl != null) {
                boolValueOf4 = Boolean.valueOf(awemeControl.canShare());
            } else {
                boolValueOf4 = null;
            }
            serverExtra.aac = boolValueOf4;
            AwemeStatus status = aweme.getStatus();
            if (status != null) {
                boolValueOf5 = Boolean.valueOf(status.isReviewed());
            } else {
                boolValueOf5 = null;
            }
            serverExtra.asr = boolValueOf5;
            SharePrefCacheItem<Integer> sharePrefCacheItemLIZIZ = C818910Vxe.LIZ.LIZIZ();
            if (sharePrefCacheItemLIZIZ != null) {
                cache = sharePrefCacheItemLIZIZ.getCache();
            } else {
                cache = null;
            }
            serverExtra.sd = cache;
            serverExtra.ap = Boolean.valueOf(aweme.isPreventDownload());
            AwemeStatus status2 = aweme.getStatus();
            if (status2 != null) {
                boolValueOf6 = Boolean.valueOf(status2.isAllowShare());
            } else {
                boolValueOf6 = null;
            }
            serverExtra.asa = boolValueOf6;
            AwemeStatus status3 = aweme.getStatus();
            if (status3 != null) {
                numValueOf3 = Integer.valueOf(status3.getDownloadStatus());
            } else {
                numValueOf3 = null;
            }
            serverExtra.asd = numValueOf3;
            VideoControl videoControl2 = aweme.getVideoControl();
            if (videoControl2 != null) {
                bool = videoControl2.allowDownload;
            }
            serverExtra.ad = bool;
            return serverExtra;
        }
    }

    public static final ACLCommonStruct LIZ() {
        return (ACLCommonStruct) LIZ.getValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACLCommonStruct = [");
        sb.append(LIZ());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }
}
