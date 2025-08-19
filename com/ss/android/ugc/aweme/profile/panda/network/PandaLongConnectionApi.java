package com.ss.android.ugc.aweme.profile.panda.network;

import O.O;
import X.C19279910Oc;
import X.C19282610Pd;
import X.C19282810Pf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PandaLongConnectionApi {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PandaLongConnectionApi[] $VALUES;
    public static final PandaLongConnectionApi ClueCallEvaluation;
    public static final PandaLongConnectionApi CollectPoiGrouponRemindDot;
    public static final PandaLongConnectionApi CompilationRedDot;
    public static final PandaLongConnectionApi FollowCollectFolderRedDot;
    public final String bizId;
    public Function1<Object, Unit> block;
    public final boolean needAutoRegister;
    public Class<?> resultType;

    public PandaLongConnectionApi() {
        throw null;
    }

    public static EnumEntries<PandaLongConnectionApi> getEntries() {
        return $ENTRIES;
    }

    public final String getBizId() {
        return this.bizId;
    }

    public final Function1<Object, Unit> getBlock() {
        return this.block;
    }

    public final boolean getNeedAutoRegister() {
        return this.needAutoRegister;
    }

    public final Class<?> getResultType() {
        return this.resultType;
    }

    public static PandaLongConnectionApi[] values() {
        return (PandaLongConnectionApi[]) $VALUES.clone();
    }

    static {
        PandaLongConnectionApi pandaLongConnectionApi = new PandaLongConnectionApi("CollectPoiGrouponRemindDot", 0, "mall_collect_group_bubble_red_dot", false, C19282610Pd.class, null, 8, null);
        CollectPoiGrouponRemindDot = pandaLongConnectionApi;
        PandaLongConnectionApi pandaLongConnectionApi2 = new PandaLongConnectionApi("FollowCollectFolderRedDot", 1, "follow_collects_red_dot", false, C19282810Pf.class, null, 8, null);
        FollowCollectFolderRedDot = pandaLongConnectionApi2;
        PandaLongConnectionApi pandaLongConnectionApi3 = new PandaLongConnectionApi("CompilationRedDot", 2, "mix_collects_red_dot", false, C19279910Oc.class, null, 8, null);
        CompilationRedDot = pandaLongConnectionApi3;
        PandaLongConnectionApi pandaLongConnectionApi4 = new PandaLongConnectionApi("ClueCallEvaluation", 3, "clue_call_evaluation", false, C19279910Oc.class, null, 8, null);
        ClueCallEvaluation = pandaLongConnectionApi4;
        PandaLongConnectionApi[] pandaLongConnectionApiArr = {pandaLongConnectionApi, pandaLongConnectionApi2, pandaLongConnectionApi3, pandaLongConnectionApi4};
        $VALUES = pandaLongConnectionApiArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pandaLongConnectionApiArr);
    }

    public final void setBlock(Function1<Object, Unit> function1) {
        this.block = function1;
    }

    public final void setResultType(Class<?> cls) {
        this.resultType = cls;
    }

    public static PandaLongConnectionApi valueOf(String str) {
        return (PandaLongConnectionApi) Enum.valueOf(PandaLongConnectionApi.class, str);
    }

    public final void onReceivedMsg(C19279910Oc c19279910Oc) {
        try {
            String strLIZIZ = null;
            if (!this.needAutoRegister) {
                Function1<Object, Unit> function1 = this.block;
                if (function1 != null) {
                    if (c19279910Oc != null) {
                        strLIZIZ = c19279910Oc.LIZIZ();
                    }
                    function1.invoke(strLIZIZ);
                    return;
                }
                return;
            }
            if (this.resultType != null) {
                if (c19279910Oc != null) {
                    strLIZIZ = c19279910Oc.LIZIZ();
                }
                Object objLIZJ = JsonParseUtils.LIZJ(strLIZIZ, this.resultType);
                Function1<Object, Unit> function12 = this.block;
                if (function12 != null) {
                    function12.invoke(objLIZJ);
                    return;
                }
                return;
            }
            Class<IPandaNetUrl> cls = PandaNetworkRetrofitMaker.LIZ;
            PandaNetworkRetrofitMaker.LIZ(O.C("类型biz=", this.bizId, " 请检查传入的参数是否符合需求！！！"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.n.pan41", "orec3ms", "java/lang/Throwable", ProfileManager.VERSION);
            Class<IPandaNetUrl> cls2 = PandaNetworkRetrofitMaker.LIZ;
            PandaNetworkRetrofitMaker.LIZ(O.C("类型biz=", this.bizId, " 数据解析失败 message=", th.getMessage()));
        }
    }

    public PandaLongConnectionApi(String str, int i, String str2, boolean z, Class cls, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        cls = (i2 & 4) != 0 ? null : cls;
        function1 = (i2 & 8) != 0 ? null : function1;
        this.bizId = str2;
        this.needAutoRegister = z;
        this.resultType = cls;
        this.block = function1;
    }
}
