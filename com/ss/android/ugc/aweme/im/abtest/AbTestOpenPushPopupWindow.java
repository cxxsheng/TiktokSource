package com.ss.android.ugc.aweme.im.abtest;

import X.C02TQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.OpenPushPopupWindowSetting;
import com.ss.android.ugc.aweme.im.service.service.IImMiscService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@ABKey("im_message_tab_alert_push_guide")
/* loaded from: classes38.dex */
public final class AbTestOpenPushPopupWindow {

    @Group(isDefault = true, value = "对照组")
    public static final Data LIZ = new Data(false, 1, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(124));

    /* loaded from: classes36.dex */
    public static final class Data {

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("has_exit_logic")
        public final boolean hasExitLogic;

        @SerializedName("show_type")
        public final int showType;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.showType), Boolean.valueOf(this.hasExitLogic)};
        }

        public final Data copy(boolean z, int i, boolean z2) {
            return new Data(z, i, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Data) {
                return CheckNpe.checkEqual(((Data) obj).getObjects(), getObjects());
            }
            return false;
        }

        public Class getGsonSetClass() {
            return Data.class;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public void setGsonField(String str, Object obj) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1903312068) {
                if (str.equals("show_type")) {
                    this.showType = C02TQ.LIZLLL(obj);
                }
            } else if (iHashCode == -1298848381) {
                if (str.equals("enable")) {
                    this.enable = C02TQ.LIZ(obj);
                }
            } else if (iHashCode == -194430014 && str.equals("has_exit_logic")) {
                this.hasExitLogic = C02TQ.LIZ(obj);
            }
        }

        public String toString() {
            return CheckNpe.toStringFormat("AbTestOpenPushPopupWindow$Data:%s,%s,%s", getObjects());
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final boolean getHasExitLogic() {
            return this.hasExitLogic;
        }

        public final int getShowType() {
            return this.showType;
        }

        public Data() {
            this(false, 1, false);
        }

        public Data(boolean z, int i, boolean z2) {
            this.enable = z;
            this.showType = i;
            this.hasExitLogic = z2;
        }
    }

    public static boolean LIZ() {
        Integer numValueOf;
        if (((Data) LIZIZ.getValue()).getEnable()) {
            Integer[] numArrLIZ = OpenPushPopupWindowSetting.LIZ();
            IImMiscService miscService = IMInternalProxy.get().getMiscService();
            if (miscService != null) {
                numValueOf = Integer.valueOf(miscService.getCurrentUserActiveLevel());
            } else {
                numValueOf = null;
            }
            if (ArraysKt___ArraysKt.contains(numArrLIZ, numValueOf)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
