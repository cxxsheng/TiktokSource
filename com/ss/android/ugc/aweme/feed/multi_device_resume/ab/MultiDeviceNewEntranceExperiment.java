package com.ss.android.ugc.aweme.feed.multi_device_resume.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@ABKey("multi_device_new_entrance_setting")
/* loaded from: classes45.dex */
public final class MultiDeviceNewEntranceExperiment {
    public static final MultiDeviceNewEntranceExperiment INSTANCE = new MultiDeviceNewEntranceExperiment();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true, value = "默认")
    public static final PlayableStuckCheckInfo f38default = new PlayableStuckCheckInfo(CollectionsKt__CollectionsKt.arrayListOf("homepage_hot"));
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(391));
    public static final Lazy tabList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(392));

    public static final class PlayableStuckCheckInfo {

        @SerializedName("multi_device_continue_play_scene_list")
        public final ArrayList<String> list;

        public final PlayableStuckCheckInfo copy(ArrayList<String> arrayList) {
            return new PlayableStuckCheckInfo(arrayList);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PlayableStuckCheckInfo) && Intrinsics.areEqual(this.list, ((PlayableStuckCheckInfo) obj).list);
        }

        public int hashCode() {
            ArrayList<String> arrayList = this.list;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayableStuckCheckInfo(list=");
            sb.append(this.list);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final ArrayList<String> getList() {
            return this.list;
        }

        public PlayableStuckCheckInfo() {
            this(CollectionsKt__CollectionsKt.arrayListOf("homepage_hot"));
        }

        public PlayableStuckCheckInfo(ArrayList<String> arrayList) {
            this.list = arrayList;
        }
    }

    public final PlayableStuckCheckInfo getConfig() {
        return (PlayableStuckCheckInfo) config$delegate.getValue();
    }

    public final ArrayList<String> getTabList() {
        return (ArrayList) tabList$delegate.getValue();
    }
}
