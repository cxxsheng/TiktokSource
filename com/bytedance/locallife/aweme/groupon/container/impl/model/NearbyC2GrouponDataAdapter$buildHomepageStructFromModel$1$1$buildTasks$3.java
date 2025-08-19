package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C021S;
import X.C021T;
import X.C963430b4M;
import X.C963440b4N;
import X.C963450b4O;
import X.C963460b4P;
import X.C963660b4j;
import X.C963670b4k;
import X.C963720b4p;
import X.C963730b4q;
import X.C972460bIv;
import X.C973380bKP;
import X.C973460bKX;
import X.C973690bKu;
import X.C973740bKz;
import X.C980970bWe;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$3", f = "NearbyC2GrouponDataAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C973690bKu $model;
    public final /* synthetic */ C973460bKX $struct;
    public final /* synthetic */ C972460bIv $trace;
    public int label;
    public final /* synthetic */ NearbyC2GrouponDataAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$3(C972460bIv c972460bIv, NearbyC2GrouponDataAdapter nearbyC2GrouponDataAdapter, C973460bKX c973460bKX, C973690bKu c973690bKu, Continuation<? super NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$3> continuation) {
        super(2, continuation);
        this.$trace = c972460bIv;
        this.this$0 = nearbyC2GrouponDataAdapter;
        this.$struct = c973460bKX;
        this.$model = c973690bKu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$3(this.$trace, this.this$0, this.$struct, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GrouponNode grouponNode;
        Boolean boolLIZIZ;
        List<ClickThroughDialogDataStruct> listLIZ;
        List<PopupDataStruct> listLIZ2;
        GrouponNode grouponNode2;
        String strLJFF;
        C963730b4q c963730b4qLIZ;
        Object obj2;
        Object obj3;
        T tLIZ;
        C963460b4P c963460b4PLIZ;
        Object obj4;
        T tLIZ2;
        Object obj5;
        C963660b4j c963660b4jLIZ;
        Object obj6;
        C963430b4M c963430b4MLIZ;
        Object obj7;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C972460bIv c972460bIv = this.$trace;
            if (c972460bIv != null) {
                C972460bIv.LIZ(c972460bIv, "buildStructFromFloat_start");
            }
            NearbyC2GrouponDataAdapter nearbyC2GrouponDataAdapter = this.this$0;
            C973460bKX c973460bKX = this.$struct;
            C973690bKu c973690bKu = this.$model;
            nearbyC2GrouponDataAdapter.getClass();
            Map<String, GrouponNode> mapLIZ = c973690bKu.LIZ();
            List<PopupDataStruct> list = null;
            if (mapLIZ != null && (grouponNode = mapLIZ.get("float")) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                List<String> listLJ = grouponNode.LJ();
                if (listLJ != null) {
                    List<PopupDataStruct> listLIZ3 = null;
                    boolLIZIZ = null;
                    listLIZ = null;
                    listLIZ2 = null;
                    for (Object obj8 : listLJ) {
                        Map<String, GrouponNode> mapLIZ2 = c973690bKu.LIZ();
                        if (mapLIZ2 != null && (grouponNode2 = mapLIZ2.get(obj8)) != null && (strLJFF = grouponNode2.LJFF()) != null) {
                            switch (strLJFF.hashCode()) {
                                case -1461272311:
                                    if (strLJFF.equals("float_popup")) {
                                        if (grouponNode2.LJIIIIZZ()) {
                                            C963720b4p c963720b4p = (C963720b4p) C973380bKP.LIZIZ(grouponNode2.LIZJ(), C963720b4p.class);
                                            if (c963720b4p != null && (c963730b4qLIZ = c963720b4p.LIZ()) != null) {
                                                listLIZ3 = c963730b4qLIZ.LIZ();
                                            } else {
                                                listLIZ3 = null;
                                                if (c963720b4p != null) {
                                                }
                                                boolLIZIZ = null;
                                                break;
                                            }
                                            C963730b4q c963730b4qLIZ2 = c963720b4p.LIZ();
                                            if (c963730b4qLIZ2 != null) {
                                                boolLIZIZ = c963730b4qLIZ2.LIZIZ();
                                                break;
                                            } else {
                                                boolLIZIZ = null;
                                            }
                                        } else {
                                            Map<String, Object> mapLIZ3 = grouponNode2.LIZ();
                                            if (mapLIZ3 != null) {
                                                obj2 = mapLIZ3.get("node_info");
                                            } else {
                                                obj2 = null;
                                            }
                                            boolean z = obj2 instanceof Map;
                                            if (z) {
                                                obj3 = obj2;
                                            } else {
                                                obj3 = null;
                                            }
                                            Map map = (Map) obj3;
                                            if (map != null) {
                                                Type type = new TypeToken<List<? extends PopupDataStruct>>() { // from class: X.0bK7
                                                }.getType();
                                                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                                                listLIZ3 = (List) C973740bKz.LIZIZ("popup_list", map, type);
                                            } else {
                                                listLIZ3 = null;
                                            }
                                            if (!z) {
                                                obj2 = null;
                                            }
                                            Map map2 = (Map) obj2;
                                            if (map2 != null) {
                                                Type type2 = new TypeToken<Boolean>() { // from class: X.0bKO
                                                }.getType();
                                                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                                                boolLIZIZ = (Boolean) C973740bKz.LIZIZ("skip_update_pop_view", map2, type2);
                                                break;
                                            } else {
                                                boolLIZIZ = null;
                                                break;
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                    break;
                                case -488039068:
                                    if (strLJFF.equals("float_top_groupon_tab_guide")) {
                                        if (grouponNode2.LJIIIIZZ()) {
                                            C963450b4O c963450b4O = (C963450b4O) C973380bKP.LIZIZ(grouponNode2.LIZJ(), C963450b4O.class);
                                            if (c963450b4O != null && (c963460b4PLIZ = c963450b4O.LIZ()) != null) {
                                                tLIZ = c963460b4PLIZ.LIZ();
                                            } else {
                                                tLIZ = 0;
                                            }
                                            objectRef.element = tLIZ;
                                            break;
                                        } else {
                                            Map<String, Object> mapLIZ4 = grouponNode2.LIZ();
                                            if (mapLIZ4 != null) {
                                                obj4 = mapLIZ4.get("node_info");
                                            } else {
                                                obj4 = null;
                                            }
                                            if (!(obj4 instanceof Map)) {
                                                obj4 = null;
                                            }
                                            Map map3 = (Map) obj4;
                                            if (map3 != null && (obj5 = map3.get("top_groupon_tab_guide")) != null) {
                                                boolean z2 = obj5 instanceof C980970bWe;
                                                tLIZ2 = obj5;
                                                if (!z2) {
                                                    try {
                                                        tLIZ2 = C021T.LIZ(C021S.LJIIIIZZ(obj5), C980970bWe.class);
                                                    } catch (IllegalStateException e) {
                                                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.mo.nea1", "buildStructFromFloat", "java/lang/IllegalStateException", ProfileManager.VERSION);
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("obtain raw object error: ");
                                                        sb.append(Log.getStackTraceString(e));
                                                        CrashlyticsWrapper.log("GrouponDataParserTask", StringBuilderCache.release(sb));
                                                    }
                                                }
                                                objectRef.element = tLIZ2;
                                            } else {
                                                tLIZ2 = 0;
                                                objectRef.element = tLIZ2;
                                                break;
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                    break;
                                case -117040967:
                                    if (!strLJFF.equals("float_pendant")) {
                                        break;
                                    } else if (grouponNode2.LJIIIIZZ()) {
                                        C963670b4k c963670b4k = (C963670b4k) C973380bKP.LIZIZ(grouponNode2.LIZJ(), C963670b4k.class);
                                        if (c963670b4k != null && (c963660b4jLIZ = c963670b4k.LIZ()) != null) {
                                            listLIZ = c963660b4jLIZ.LIZ();
                                            break;
                                        } else {
                                            listLIZ = null;
                                            break;
                                        }
                                    } else {
                                        Map<String, Object> mapLIZ5 = grouponNode2.LIZ();
                                        if (mapLIZ5 != null) {
                                            obj6 = mapLIZ5.get("node_info");
                                        } else {
                                            obj6 = null;
                                        }
                                        if (!(obj6 instanceof Map)) {
                                            obj6 = null;
                                        }
                                        Map map4 = (Map) obj6;
                                        if (map4 != null) {
                                            Type type3 = new TypeToken<List<? extends ClickThroughDialogDataStruct>>() { // from class: X.0bJy
                                            }.getType();
                                            Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                                            listLIZ = (List) C973740bKz.LIZIZ("pendant_list", map4, type3);
                                            break;
                                        } else {
                                            listLIZ = null;
                                        }
                                    }
                                    break;
                                case 1888983490:
                                    if (!strLJFF.equals("float_bottom_bar")) {
                                        break;
                                    } else if (grouponNode2.LJIIIIZZ()) {
                                        C963440b4N c963440b4N = (C963440b4N) C973380bKP.LIZIZ(grouponNode2.LIZJ(), C963440b4N.class);
                                        if (c963440b4N != null && (c963430b4MLIZ = c963440b4N.LIZ()) != null) {
                                            listLIZ2 = c963430b4MLIZ.LIZ();
                                            break;
                                        } else {
                                            listLIZ2 = null;
                                            break;
                                        }
                                    } else {
                                        Map<String, Object> mapLIZ6 = grouponNode2.LIZ();
                                        if (mapLIZ6 != null) {
                                            obj7 = mapLIZ6.get("node_info");
                                        } else {
                                            obj7 = null;
                                        }
                                        if (!(obj7 instanceof Map)) {
                                            obj7 = null;
                                        }
                                        Map map5 = (Map) obj7;
                                        if (map5 != null) {
                                            Type type4 = new TypeToken<List<? extends PopupDataStruct>>() { // from class: X.0bK8
                                            }.getType();
                                            Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
                                            listLIZ2 = (List) C973740bKz.LIZIZ("bottom_bar_list", map5, type4);
                                            break;
                                        } else {
                                            listLIZ2 = null;
                                        }
                                    }
                                    break;
                            }
                        }
                    }
                    list = listLIZ3;
                } else {
                    boolLIZIZ = null;
                    listLIZ = null;
                    listLIZ2 = null;
                }
                c973460bKX.n = list;
                c973460bKX.o = boolLIZIZ;
                c973460bKX.r = listLIZ;
                c973460bKX.q = (C980970bWe) objectRef.element;
                c973460bKX.p = listLIZ2;
            }
            C972460bIv c972460bIv2 = this.$trace;
            if (c972460bIv2 != null) {
                C972460bIv.LIZ(c972460bIv2, "buildStructFromFloat_end");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
