package com.bytedance.live.richcontent.engine;

import X.C1589190rLe;
import X.C1592980rRl;
import X.C1592990rRm;
import X.C1594220rTl;
import X.C1594230rTm;
import X.C1595670rW6;
import X.C1595680rW7;
import X.C1595690rW8;
import X.C1595760rWF;
import X.C1595910rWU;
import X.InterfaceC1577670r34;
import X.InterfaceC1589480rM7;
import X.InterfaceC1593020rRp;
import X.InterfaceC1593040rRr;
import X.InterfaceC1595950rWY;
import X.InterfaceC1595970rWa;
import X.RunnableC1595710rWA;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.service.richcontent.config.LiveRichContentConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.richcontent.ResourceInfo;
import com.bytedance.live.richcontent.engine.SpanRendClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SpanRendClient {
    public final Map<Class<? extends InterfaceC1589480rM7>, InterfaceC1593020rRp<? extends InterfaceC1589480rM7>> LIZ;
    public final List<InterfaceC1593040rRr> LIZIZ;
    public final List<InterfaceC1593040rRr> LIZJ;
    public final C1595680rW7 LIZLLL;
    public final ExecutorService LJ;
    public final C1595690rW8 LJFF;
    public final C1595670rW6 LJI;

    public enum RendType {
        ALL,
        TEXT,
        TEXT_AND_SYNC_RESOURCE,
        RESOURCE
    }

    public final <T extends InterfaceC1589480rM7> InterfaceC1593020rRp<T> LIZ(T content) {
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC1593020rRp<T> interfaceC1593020rRp = (InterfaceC1593020rRp) this.LIZ.get(content.getClass());
        if (interfaceC1593020rRp == null) {
            C1595670rW6 c1595670rW6 = this.LJI;
            c1595670rW6.getClass();
            InterfaceC1595950rWY interfaceC1595950rWY = c1595670rW6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFindContentRenderFailed, content is ");
            sb.append(content);
            interfaceC1595950rWY.LIZIZ(StringBuilderCache.release(sb), null);
            return null;
        }
        return interfaceC1593020rRp;
    }

    public final C1592980rRl LJ(C1589190rLe richContent, C1594220rTl config) {
        Intrinsics.checkNotNullParameter(richContent, "richContent");
        Intrinsics.checkNotNullParameter(config, "config");
        return ((RunnableC1595710rWA) LIZIZ(RendType.TEXT_AND_SYNC_RESOURCE, new C1592990rRm(richContent, config), null)).a;
    }

    public final InterfaceC1577670r34 LIZJ(C1589190rLe richContent, C1594220rTl config, InterfaceC1595970rWa callback) {
        Intrinsics.checkNotNullParameter(richContent, "richContent");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LIZIZ(RendType.ALL, new C1592990rRm(richContent, config), callback);
    }

    public final InterfaceC1577670r34 LIZLLL(C1592980rRl spanRendResult, C1594220rTl config, InterfaceC1595970rWa callback) {
        Intrinsics.checkNotNullParameter(spanRendResult, "spanRendResult");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LIZIZ(RendType.RESOURCE, new C1592990rRm(spanRendResult, config), callback);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0rW7] */
    public SpanRendClient(LiveRichContentConfig config, C1595690rW8 resourceManager, final C1595670rW6 monitor) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(resourceManager, "resourceManager");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.LJFF = resourceManager;
        this.LJI = monitor;
        this.LIZ = config.LJ;
        this.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1593040rRr() { // from class: X.0rQS
            @Override // X.InterfaceC1593040rRr
            public final void LIZ(SpanRendClient client, C1592990rRm rendItem) {
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(rendItem, "rendItem");
                StringBuilder sb = new StringBuilder();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (InterfaceC1589480rM7 interfaceC1589480rM7 : rendItem.LIZ.LIZ) {
                    InterfaceC1593020rRp interfaceC1593020rRpLIZ = client.LIZ(interfaceC1589480rM7);
                    if (interfaceC1593020rRpLIZ != null) {
                        String strLJI = interfaceC1593020rRpLIZ.LJI(interfaceC1589480rM7);
                        if (strLJI.length() > 0) {
                            linkedHashMap.put(interfaceC1589480rM7, new C961290b0u(sb.length(), sb.length() + strLJI.length()));
                            sb.append(strLJI);
                        }
                    }
                }
                rendItem.LIZJ = new SpannableString(sb);
                rendItem.LIZLLL = linkedHashMap;
            }
        }, new InterfaceC1593040rRr() { // from class: X.0rWI
            @Override // X.InterfaceC1593040rRr
            public final void LIZ(SpanRendClient client, C1592990rRm rendItem) {
                boolean zBooleanValue;
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(rendItem, "rendItem");
                C1595890rWS c1595890rWS = rendItem.LIZ.LIZIZ;
                if (c1595890rWS != null) {
                    ArrayList arrayList = new ArrayList();
                    Integer num = c1595890rWS.LIZ;
                    if (num != null) {
                        arrayList.add(new ForegroundColorSpan(num.intValue()));
                    }
                    if (c1595890rWS.LIZLLL) {
                        arrayList.add(new StyleSpan(1));
                    }
                    if (c1595890rWS.LJ) {
                        arrayList.add(new StyleSpan(2));
                    }
                    if (c1595890rWS.LJFF) {
                        arrayList.add(new UnderlineSpan());
                    }
                    Integer num2 = c1595890rWS.LIZIZ;
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        Boolean bool = c1595890rWS.LIZJ;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        arrayList.add(new AbsoluteSizeSpan(iIntValue, zBooleanValue));
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object span = it.next();
                        Intrinsics.checkNotNullParameter(span, "span");
                        SpannableString spannableString = rendItem.LIZJ;
                        if (spannableString != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, span, 0, spannableString.length(), 33);
                        }
                    }
                }
            }
        }, new InterfaceC1593040rRr() { // from class: X.0rRq
            @Override // X.InterfaceC1593040rRr
            public final void LIZ(SpanRendClient client, C1592990rRm rendItem) {
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(rendItem, "rendItem");
                for (InterfaceC1589480rM7 interfaceC1589480rM7 : rendItem.LIZ.LIZ) {
                    InterfaceC1593020rRp interfaceC1593020rRpLIZ = client.LIZ(interfaceC1589480rM7);
                    if (interfaceC1593020rRpLIZ != null) {
                        interfaceC1593020rRpLIZ.LJ(rendItem, interfaceC1589480rM7);
                    }
                }
            }
        }, new InterfaceC1593040rRr() { // from class: X.0rRo
            @Override // X.InterfaceC1593040rRr
            public final void LIZ(SpanRendClient client, C1592990rRm rendItem) {
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(rendItem, "rendItem");
                for (InterfaceC1589480rM7 interfaceC1589480rM7 : rendItem.LIZ.LIZ) {
                    InterfaceC1593020rRp interfaceC1593020rRpLIZ = client.LIZ(interfaceC1589480rM7);
                    if (interfaceC1593020rRpLIZ != null) {
                        interfaceC1593020rRpLIZ.LIZJ(rendItem, interfaceC1589480rM7);
                    }
                }
            }
        }, new InterfaceC1593040rRr() { // from class: X.0rRn
            @Override // X.InterfaceC1593040rRr
            public final void LIZ(SpanRendClient client, C1592990rRm rendItem) {
                List<C039O> listLJFF;
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(rendItem, "rendItem");
                for (InterfaceC1589480rM7 interfaceC1589480rM7 : rendItem.LIZ.LIZ) {
                    InterfaceC1593020rRp interfaceC1593020rRpLIZ = client.LIZ(interfaceC1589480rM7);
                    if (interfaceC1593020rRpLIZ != null && (listLJFF = interfaceC1593020rRpLIZ.LJFF(interfaceC1589480rM7)) != null) {
                        Iterator<T> it = listLJFF.iterator();
                        while (it.hasNext()) {
                            ResourceInfo resourceInfo = new ResourceInfo((C039O) it.next(), interfaceC1589480rM7);
                            if (rendItem.LJ == null) {
                                rendItem.LJ = new ArrayList();
                            }
                            List<ResourceInfo> list = rendItem.LJ;
                            if (list != null) {
                                list.add(resourceInfo);
                            }
                            interfaceC1593020rRpLIZ.LIZLLL(rendItem, interfaceC1589480rM7, resourceInfo.LIZ);
                        }
                    }
                }
            }
        });
        this.LIZJ = config.LJFF;
        this.LIZLLL = new InterfaceC1593040rRr(monitor) { // from class: X.0rW7
            public final C1595670rW6 LIZ;

            {
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                this.LIZ = monitor;
            }

            @Override // X.InterfaceC1593040rRr
            public final void LIZ(SpanRendClient client, C1592990rRm rendItem) {
                Drawable drawableLIZ;
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(rendItem, "rendItem");
                List<ResourceInfo> listLIZLLL = rendItem.LIZLLL();
                C1595690rW8 c1595690rW8 = client.LJFF;
                if (listLIZLLL != null) {
                    for (ResourceInfo resourceInfo : listLIZLLL) {
                        C039O resource = resourceInfo.LIZ;
                        InterfaceC1589480rM7 content = resourceInfo.LIZIZ;
                        C1594230rTm config2 = rendItem.LIZIZ;
                        c1595690rW8.getClass();
                        Intrinsics.checkNotNullParameter(resource, "resource");
                        Intrinsics.checkNotNullParameter(content, "content");
                        Intrinsics.checkNotNullParameter(config2, "config");
                        try {
                            c1595690rW8.LIZIZ.LIZJ(resource);
                            InterfaceC1595940rWX interfaceC1595940rWXLIZ = c1595690rW8.LIZ(resource);
                            if (!(interfaceC1595940rWXLIZ instanceof InterfaceC1595720rWB)) {
                                interfaceC1595940rWXLIZ = null;
                            }
                            InterfaceC1595720rWB interfaceC1595720rWB = (InterfaceC1595720rWB) interfaceC1595940rWXLIZ;
                            if (interfaceC1595720rWB != null && (drawableLIZ = interfaceC1595720rWB.LIZ(config2, resource, content)) != null) {
                                c1595690rW8.LIZIZ.LIZLLL(resource);
                                if (resourceInfo.LIZJ == ResourceInfo.State.READY) {
                                    ResourceInfo.State state = ResourceInfo.State.SUCCESS;
                                    Intrinsics.checkNotNullParameter(state, "<set-?>");
                                    resourceInfo.LIZJ = state;
                                    InterfaceC1593020rRp interfaceC1593020rRpLIZ = client.LIZ(resourceInfo.LIZIZ);
                                    if (interfaceC1593020rRpLIZ != null) {
                                        interfaceC1593020rRpLIZ.LIZIZ(rendItem, resourceInfo.LIZIZ, resourceInfo.LIZ, drawableLIZ);
                                    }
                                } else {
                                    this.LIZ.LJFF(resourceInfo, true);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.l.ric4.res2.res36", "losy", "java/lang/Exception", ProfileManager.VERSION);
                            c1595690rW8.LIZIZ.LIZIZ(resource, e.getMessage(), e);
                        }
                    }
                }
            }
        };
        this.LJ = config.LJI.LIZ();
    }

    public final InterfaceC1577670r34 LIZIZ(RendType rendType, C1592990rRm rendItem, InterfaceC1595970rWa interfaceC1595970rWa) {
        boolean z;
        ArrayList arrayList;
        try {
            this.LJI.LJ(rendItem, rendType.name());
            int i = C1595910rWU.LIZ[rendType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            arrayList = new ArrayList();
                            arrayList.add(this.LIZLLL);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        arrayList = new ArrayList();
                        arrayList.addAll(this.LIZIZ);
                        arrayList.addAll(this.LIZJ);
                        arrayList.add(this.LIZLLL);
                    }
                } else {
                    arrayList = new ArrayList();
                    arrayList.addAll(this.LIZIZ);
                    arrayList.addAll(this.LIZJ);
                }
            } else {
                arrayList = new ArrayList();
                arrayList.addAll(this.LIZIZ);
                arrayList.addAll(this.LIZJ);
                arrayList.add(this.LIZLLL);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC1593040rRr) it.next()).LIZ(this, rendItem);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.l.ric4.eng.SpanRendClient", "rend", "java/lang/Exception", ProfileManager.VERSION);
            this.LJI.LIZ(rendItem, null, e.getMessage(), e);
        }
        if ((rendType == RendType.ALL || rendType == RendType.RESOURCE) && !rendItem.LJ()) {
            z = true;
        } else {
            z = false;
        }
        C1595670rW6 c1595670rW6 = this.LJI;
        c1595670rW6.getClass();
        Intrinsics.checkNotNullParameter(rendItem, "rendItem");
        c1595670rW6.LIZ.supportDebugInfo();
        if (z) {
            C1595760rWF c1595760rWF = new C1595760rWF(this, this.LJI, rendItem, interfaceC1595970rWa);
            C1594230rTm c1594230rTm = rendItem.LIZIZ;
            if ((c1594230rTm instanceof C1594230rTm) && c1594230rTm != null && c1594230rTm.LIZ) {
                this.LJ.submit(c1595760rWF);
                return c1595760rWF;
            }
            c1595760rWF.run();
            return c1595760rWF;
        }
        RunnableC1595710rWA runnableC1595710rWA = new RunnableC1595710rWA(interfaceC1595970rWa, rendItem.LIZJ());
        runnableC1595710rWA.run();
        return runnableC1595710rWA;
    }
}
