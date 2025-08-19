package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import X.C0U9G;
import X.C0U9H;
import X.C731830SgU;
import X.C771720U8x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.EnableNoteImageTemplateListScrollIdlePreload;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniPixelTemplateComponent$sceneActions$1$13 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    public InfiniPixelTemplateComponent$sceneActions$1$13(Object obj) {
        super(2, obj, InfiniPixelTemplateComponent.class, "preload", "preload(II)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2) {
        C771720U8x c771720U8x;
        List<C0U9H> list;
        Object next;
        List<C0U9G> listSubList;
        InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) this.receiver;
        infiniPixelTemplateComponent.getClass();
        if (System.currentTimeMillis() - infiniPixelTemplateComponent.D > 500) {
            infiniPixelTemplateComponent.D = System.currentTimeMillis();
            if (i <= i2 && ((Boolean) EnableNoteImageTemplateListScrollIdlePreload.LIZ.getValue()).booleanValue() && (c771720U8x = infiniPixelTemplateComponent.z) != null && (list = c771720U8x.LIZ) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C0U9H) next).LJ) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C0U9H c0u9h = (C0U9H) next;
                if (c0u9h != null) {
                    C731830SgU c731830SgU = C731830SgU.LIZJ;
                    c731830SgU.LIZ("preload template tab: " + c0u9h.LIZIZ);
                    List<C0U9G> list2 = c0u9h.LIZJ;
                    if (list2 != null && !list2.isEmpty()) {
                        if (i < 0) {
                            i = 0;
                        }
                        List<C0U9G> list3 = c0u9h.LIZJ;
                        Intrinsics.checkNotNull(list3);
                        if (i2 > list3.size() - 1) {
                            List<C0U9G> list4 = c0u9h.LIZJ;
                            Intrinsics.checkNotNull(list4);
                            i2 = list4.size() - 1;
                        }
                        if (i <= i2) {
                            c731830SgU.LIZ("preload template list: " + i + " -- " + i2);
                            try {
                                List<C0U9G> list5 = c0u9h.LIZJ;
                                if (list5 != null && (listSubList = list5.subList(i, i2)) != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj : listSubList) {
                                        if (((C0U9G) obj).LIZLLL != null) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        Effect effect = ((C0U9G) it2.next()).LIZLLL;
                                        Intrinsics.checkNotNull(effect);
                                        arrayList2.add(effect);
                                    }
                                    infiniPixelTemplateComponent.T0().preload(arrayList2);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ima1.pix5.inf101", "pre", "java/lang/Exception", ProfileManager.VERSION);
                                C731830SgU.LIZJ.LJ(e.getMessage());
                            }
                        }
                    }
                }
            }
        }
    }
}
