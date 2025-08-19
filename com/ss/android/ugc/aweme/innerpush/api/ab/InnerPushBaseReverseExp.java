package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("inner_push_base_reverse_exp")
/* loaded from: classes44.dex */
public final class InnerPushBaseReverseExp {
    public static final InnerPushBaseReverseExp INSTANCE = new InnerPushBaseReverseExp();

    @Group(isDefault = true, value = "对照组")
    public static final BaseReverseConfig DEFAULT = new BaseReverseConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(350));

    public static final class BaseReverseConfig {

        @SerializedName("group_list")
        public List<String> groupList;

        @SerializedName("id_list")
        public List<String> idList;

        @SerializedName("type_list")
        public List<String> typeList;

        public final List<String> getGroupList() {
            return this.groupList;
        }

        public final List<String> getIdList() {
            return this.idList;
        }

        public final List<String> getTypeList() {
            return this.typeList;
        }

        public final void setGroupList(List<String> list) {
            this.groupList = list;
        }

        public final void setIdList(List<String> list) {
            this.idList = list;
        }

        public final void setTypeList(List<String> list) {
            this.typeList = list;
        }
    }

    public final BaseReverseConfig getDEFAULT() {
        return DEFAULT;
    }

    public final BaseReverseConfig getValue() {
        return (BaseReverseConfig) value$delegate.getValue();
    }
}
