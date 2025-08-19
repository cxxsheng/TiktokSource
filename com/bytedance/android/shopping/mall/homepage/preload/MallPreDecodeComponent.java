package com.bytedance.android.shopping.mall.homepage.preload;

import X.C0NAP;
import X.C0NAW;
import X.C0NAX;
import X.C0NAZ;
import X.C0NBD;
import X.C593820NAr;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallPreDecodeComponent extends C0NAW<Object> {
    public static volatile boolean LJII;
    public static final CopyOnWriteArrayList<String> LJIIIIZZ = new CopyOnWriteArrayList<>();
    public final C0NAP LIZLLL;
    public final List<String> LJ;
    public final Map<String, List<String>> LJFF;
    public final C0NAZ<String, List<Pair<String, Object>>> LJI;

    @Override // X.C0NAF
    public final Object LIZIZ(Map<String, ? extends Object> map) {
        return null;
    }

    public final void LJ(final IECNativeDataEngine iECNativeDataEngine) {
        List<String> list = this.LJ;
        if (list != null) {
            for (final String str : list) {
                CopyOnWriteArrayList<String> copyOnWriteArrayList = LJIIIIZZ;
                if (!copyOnWriteArrayList.contains(str)) {
                    copyOnWriteArrayList.add(str);
                    this.LIZLLL.LJI.submit(new Runnable() { // from class: X.0NAd
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZLLL(iECNativeDataEngine, "common_components", str);
                        }
                    });
                }
            }
        }
        Map<String, List<String>> map = this.LJFF;
        if (map != null) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                final String key = entry.getKey();
                for (final String str2 : entry.getValue()) {
                    CopyOnWriteArrayList<String> copyOnWriteArrayList2 = LJIIIIZZ;
                    if (!copyOnWriteArrayList2.contains(str2)) {
                        copyOnWriteArrayList2.add(str2);
                        this.LIZLLL.LJI.submit(new Runnable() { // from class: X.0NAe
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZLLL(iECNativeDataEngine, key, str2);
                            }
                        });
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MallPreDecodeComponent(C0NAP taskContext, List<String> list, Map<String, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        this.LIZLLL = taskContext;
        this.LJ = list;
        this.LJFF = map;
        this.LJI = C0NAX.LIZ;
    }

    public final void LIZLLL(IECNativeDataEngine iECNativeDataEngine, final String cardUrl, final String componentUrl) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBD c0nbd = C0NBD.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkVersionAndPreDecodeComponent, read setting decode list, url=");
        sb.append(componentUrl);
        ECMallLogUtil.LIZLLL(c0nbd, StringBuilderCache.release(sb));
        Intrinsics.checkNotNullParameter(cardUrl, "cardUrl");
        Intrinsics.checkNotNullParameter(componentUrl, "componentUrl");
        List listLIZ = C0NAX.LIZ(cardUrl);
        if (listLIZ != null) {
            Iterator it = listLIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Pair) next).getFirst(), componentUrl)) {
                    if (next != null) {
                        return;
                    }
                }
            }
        }
        if (componentUrl.length() == 0) {
            return;
        }
        iECNativeDataEngine.LJFF(componentUrl, new Function4<Boolean, Throwable, String, byte[], Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.preload.MallPreDecodeComponent$componentDecode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th, String str, byte[] bArr) {
                byte[] bArr2 = bArr;
                if (bool.booleanValue()) {
                    C593820NAr.LIZ.getClass();
                    if (bArr2 != null) {
                        TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(bArr2);
                        if (templateBundleFromTemplate.isValid()) {
                            String str2 = componentUrl;
                            MallPreDecodeComponent mallPreDecodeComponent = this;
                            String str3 = cardUrl;
                            Lazy lazy2 = ECMallLogUtil.LIZ;
                            C0NBD c0nbd2 = C0NBD.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("save component decode, componentUrl=");
                            sb2.append(str2);
                            ECMallLogUtil.LIZLLL(c0nbd2, StringBuilderCache.release(sb2));
                            C0NAZ<String, List<Pair<String, Object>>> c0naz = mallPreDecodeComponent.LJI;
                            boolean z = mallPreDecodeComponent.LIZLLL.LIZLLL;
                            List<Pair<String, Object>> listLIZJ = c0naz.LIZJ(str3);
                            if (listLIZJ == null) {
                                listLIZJ = new ArrayList<>();
                            }
                            listLIZJ.add(new Pair<>(str2, templateBundleFromTemplate));
                            if (z) {
                                c0naz.LIZ(str3, listLIZJ);
                            } else {
                                synchronized (c0naz) {
                                    c0naz.LIZIZ.put(str3, listLIZJ);
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
