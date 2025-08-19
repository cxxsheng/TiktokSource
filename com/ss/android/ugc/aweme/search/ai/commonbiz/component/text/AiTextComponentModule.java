package com.ss.android.ugc.aweme.search.ai.commonbiz.component.text;

import X.C1208670hRu;
import X.C1209290hSu;
import X.C1209300hSv;
import X.C1209470hTC;
import X.InterfaceC1208750hS2;
import X.InterfaceC1209530hTI;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule;
import io.noties.markwon.html.customdata.ICustomDataSpan;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiTextComponentModule<S> extends BaseAiComponentModule<S, C1209290hSu> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiTextComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule
    public final QGroupPresenter2 LJIJ() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        InterfaceC1208750hS2<S, C1209290hSu> interfaceC1208750hS2LJIJJLI = LJIJJLI();
        qGroupPresenter2.add(new AiTextMarkdownControlPresenter(interfaceC1208750hS2LJIJJLI));
        qGroupPresenter2.add(new C1209300hSv(interfaceC1208750hS2LJIJJLI));
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTextComponentModule(C1208670hRu bizProcessor) {
        super(bizProcessor, R.id.ixq, null, null);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
        InterfaceC1209530hTI interfaceC1209530hTI = new InterfaceC1209530hTI() { // from class: X.0hT7
            @Override // X.InterfaceC1209530hTI
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1209450hTA
            public final int[] getMediaTypes() {
                return new int[]{13, 14};
            }

            @Override // X.InterfaceC1209450hTA
            public final boolean LIZLLL(C1205890hNQ message) {
                Intrinsics.checkNotNullParameter(message, "message");
                C1209150hSg c1209150hSgLIZ = message.LIZ();
                if (c1209150hSgLIZ != null) {
                    return Intrinsics.areEqual(c1209150hSgLIZ.LIZJ(), Boolean.TRUE);
                }
                return false;
            }

            @Override // X.InterfaceC1209450hTA
            public final String LIZIZ(C1209540hTJ tag, InterfaceC1209570hTM cache) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(cache, "cache");
                String str = tag.e;
                if (str != null) {
                    return str;
                }
                String strLJI = LJI(tag, cache);
                tag.e = strLJI;
                return strLJI;
            }

            public static String LJI(C1209540hTJ c1209540hTJ, InterfaceC1209570hTM interfaceC1209570hTM) {
                boolean zAreEqual;
                C1209390hT4 c1209390hT4 = c1209540hTJ.f;
                String str = "";
                if (c1209390hT4 == null) {
                    return "";
                }
                String strLIZJ = c1209390hT4.LIZJ();
                if (strLIZJ != null) {
                    str = strLIZJ;
                }
                interfaceC1209570hTM.LIZIZ(c1209540hTJ, str);
                String strLIZJ2 = c1209390hT4.LIZJ();
                Map<String, Object> map = c1209540hTJ.b;
                if (map != null) {
                    zAreEqual = Intrinsics.areEqual(map.get("enable_click"), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                C1138790fdC c1138790fdC = new C1138790fdC(strLIZJ2, Boolean.valueOf(zAreEqual));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("<data-inline type=\"decision-rich_medias\" value=\"");
                sb.append(TextUtils.htmlEncode(GsonProtectorUtils.toJson(new Gson(), c1138790fdC)));
                sb.append("\"></data-inline>");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1209530hTI
            public final String LIZ(ICustomDataSpan span, InterfaceC1209570hTM interfaceC1209570hTM) {
                String strLIZIZ;
                C1209540hTJ c1209540hTJ;
                Intrinsics.checkNotNullParameter(span, "span");
                C1138790fdC c1138790fdC = (C1138790fdC) C1207600hQB.LIZIZ(span.getDataValue(), C1138790fdC.class);
                if (c1138790fdC != null && (strLIZIZ = c1138790fdC.LIZIZ()) != null) {
                    Object objLIZ = null;
                    if (interfaceC1209570hTM != null) {
                        objLIZ = interfaceC1209570hTM.LIZ(strLIZIZ);
                    }
                    if ((objLIZ instanceof C1209540hTJ) && (c1209540hTJ = (C1209540hTJ) objLIZ) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        C850680XIp.LIZ.getClass();
                        sb.append(C1209400hT5.LIZ(c1209540hTJ));
                        sb.append('\n');
                        String strRelease = StringBuilderCache.release(sb);
                        if (strRelease != null) {
                            return strRelease;
                        }
                    }
                    return "";
                }
                C1200500hEj.LJIIIIZZ("DecisionCustomDataHandler", "getCopyContent, span.dataValue hasn't keyword, fast ret.");
                return "";
            }

            @Override // X.InterfaceC1209450hTA
            public final C1209540hTJ LJFF(int i, C409240FuR media, InterfaceC1209570hTM cache) {
                Intrinsics.checkNotNullParameter(media, "media");
                Intrinsics.checkNotNullParameter(cache, "cache");
                return new C1209540hTJ(i, media);
            }

            @Override // X.InterfaceC1209450hTA
            public final void LJ(C1205890hNQ message, C1209540hTJ insertTag, InterfaceC1209570hTM cache) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(insertTag, "insertTag");
                Intrinsics.checkNotNullParameter(cache, "cache");
                C1209150hSg c1209150hSgLIZ = message.LIZ();
                if (c1209150hSgLIZ != null && Intrinsics.areEqual(c1209150hSgLIZ.LIZJ(), Boolean.TRUE)) {
                    if (insertTag.b == null) {
                        insertTag.b = new LinkedHashMap();
                    }
                    Map<String, Object> map = insertTag.b;
                    if (map != null) {
                        map.put("enable_click", Boolean.TRUE);
                    }
                    if (insertTag.e != null) {
                        insertTag.e = LJI(insertTag, cache);
                    }
                }
            }
        };
        int[] mediaTypes = interfaceC1209530hTI.getMediaTypes();
        int i = 0;
        do {
            C1209470hTC.LIZ.put(Integer.valueOf(mediaTypes[i]), interfaceC1209530hTI);
            i++;
        } while (i < 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f1d, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
