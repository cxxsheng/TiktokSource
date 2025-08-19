package kotlin.jvm.internal;

import X.AnonymousClass0292;
import X.AnonymousClass0294;
import X.C1031910cqo;
import X.C14PH;
import X.C1EGL;
import X.C1EGP;
import X.C1EGU;
import X.C2296541Eo5;
import X.C2296551Eo6;
import X.InterfaceC533601vn;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.render.node.GXNodeUtils;
import com.alibaba.gaiax.render.node.GXTemplateNode;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.alibaba.gaiax.utils.JsonExt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class ALambdaS33S0600000_49 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S0600000_49 aLambdaS33S0600000_49, Object obj) {
        C1EGU c1egu;
        Map<String, ? extends Object> result = (Map) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C1EGU c1egu2 = (C1EGU) aLambdaS33S0600000_49.l1;
        if (c1egu2 != null) {
            c1egu2.LJIIJ(result);
        }
        C1EGL c1egl = (C1EGL) aLambdaS33S0600000_49.l5;
        AnonymousClass0294 anonymousClass0294 = (AnonymousClass0294) aLambdaS33S0600000_49.l4;
        C1EGP c1egp = (C1EGP) aLambdaS33S0600000_49.l0;
        c1egl.getClass();
        if (anonymousClass0294 != null && (c1egu = (C1EGU) c1egp.getService(C1EGU.class)) != null) {
            c1egu.LJIILIIL(C1031910cqo.LIZ(result));
            c1egu.LJJIJIIJI();
        }
        ((InterfaceC533601vn) aLambdaS33S0600000_49.l2).LIZ(MapsKt__MapsKt.emptyMap());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0600000_49 aLambdaS33S0600000_49, Object obj) throws JSONException {
        C2296541Eo5 c2296541Eo5;
        Object next;
        if (obj != null) {
            JSONObject jSONObject = (JSONObject) obj;
            ((GXNode) aLambdaS33S0600000_49.l2).getTemplateNode().resetData();
            JSONObject extend = ((GXNode) aLambdaS33S0600000_49.l2).getTemplateNode().getExtend(jSONObject);
            if (extend != null) {
                JsonExt jsonExt = JsonExt.INSTANCE;
                String stringExt = jsonExt.getStringExt(extend, "item-type.path");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("item-type.config.");
                sb.append(stringExt);
                String stringExtCanNull = jsonExt.getStringExtCanNull(extend, StringBuilderCache.release(sb));
                List<Pair<GXTemplateItem, GXTemplateNode>> childTemplateItems = ((GXNode) aLambdaS33S0600000_49.l2).getChildTemplateItems();
                if (childTemplateItems != null && stringExtCanNull != null) {
                    Iterator<T> it = childTemplateItems.iterator();
                    while (true) {
                        c2296541Eo5 = null;
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((GXTemplateItem) ((Pair) next).getFirst()).getTemplateId(), stringExtCanNull)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Pair pair = (Pair) next;
                    if (pair != null) {
                        GXTemplateItem gXTemplateItem = (GXTemplateItem) pair.getFirst();
                        GXTemplateNode gXTemplateNode = (GXTemplateNode) pair.getSecond();
                        if (!((Map) ((Ref.ObjectRef) aLambdaS33S0600000_49.l5).element).containsKey(gXTemplateItem)) {
                            C2296541Eo5 c2296541Eo5ComputeContainerItemLayout = GXNodeUtils.INSTANCE.computeContainerItemLayout((GXTemplateContext) aLambdaS33S0600000_49.l3, (GXNode) aLambdaS33S0600000_49.l2, (C2296551Eo6) aLambdaS33S0600000_49.l4, gXTemplateItem, gXTemplateNode, jSONObject);
                            if (c2296541Eo5ComputeContainerItemLayout != null) {
                                ((Map) ((Ref.ObjectRef) aLambdaS33S0600000_49.l5).element).put(gXTemplateItem, c2296541Eo5ComputeContainerItemLayout);
                                c2296541Eo5 = c2296541Eo5ComputeContainerItemLayout;
                            }
                        } else {
                            c2296541Eo5 = (C2296541Eo5) ((Map) ((Ref.ObjectRef) aLambdaS33S0600000_49.l5).element).get(gXTemplateItem);
                        }
                        C2296551Eo6<C14PH> c2296551Eo6ComputeContainerSize = GXNodeUtils.INSTANCE.computeContainerSize((GXTemplateContext) aLambdaS33S0600000_49.l3, (GXNode) aLambdaS33S0600000_49.l2, c2296541Eo5, (JSONArray) aLambdaS33S0600000_49.l0);
                        if (c2296551Eo6ComputeContainerSize != null) {
                            ((List) aLambdaS33S0600000_49.l1).add(c2296551Eo6ComputeContainerSize);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0600000_49(C1EGU c1egu, C1EGL c1egl, AnonymousClass0294 anonymousClass0294, AnonymousClass0292 anonymousClass0292, C1EGP c1egp, InterfaceC533601vn interfaceC533601vn, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1egu;
        this.l5 = c1egl;
        this.l4 = anonymousClass0294;
        this.l3 = anonymousClass0292;
        this.l0 = c1egp;
        this.l2 = interfaceC533601vn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0600000_49(GXNode gXNode, Ref.ObjectRef objectRef, GXTemplateContext gXTemplateContext, C2296551Eo6 c2296551Eo6, JSONArray jSONArray, List list, int i) {
        super(1);
        this.$t = i;
        this.l2 = gXNode;
        this.l5 = objectRef;
        this.l3 = gXTemplateContext;
        this.l4 = c2296551Eo6;
        this.l0 = jSONArray;
        this.l1 = list;
    }
}
