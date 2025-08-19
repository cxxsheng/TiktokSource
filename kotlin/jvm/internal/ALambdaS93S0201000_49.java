package kotlin.jvm.internal;

import X.C1E4P;
import X.C468180IHl;
import X.InterfaceC2281931EDk;
import com.bytedance.android.livesdk.asr.ASRResult;
import com.bytedance.android.livesdk.asr.GiftSpeechSdkManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartSessionCache;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListAdapter;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes46.dex */
public class ALambdaS93S0201000_49 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS93S0201000_49 aLambdaS93S0201000_49, Object obj) {
        Function0 removeLister = (Function0) obj;
        Intrinsics.checkNotNullParameter(removeLister, "removeLister");
        SearchListAdapter searchListAdapter = (SearchListAdapter) aLambdaS93S0201000_49.l1;
        int i = aLambdaS93S0201000_49.i2;
        JavaOnlyArray javaOnlyArray = searchListAdapter.c.LJJ;
        if (javaOnlyArray != null && javaOnlyArray.contains(Integer.valueOf(i))) {
            if (((UIComponent) aLambdaS93S0201000_49.l0).getWidth() != 0) {
                SearchListData searchListData = ((SearchListAdapter) aLambdaS93S0201000_49.l1).c;
                if (!searchListData.LJJIIZI) {
                    searchListData.LJJIIJZLJL = ((UIComponent) aLambdaS93S0201000_49.l0).getWidth();
                    ((UIComponent) aLambdaS93S0201000_49.l0).setWidth(0);
                    ((SearchListAdapter) aLambdaS93S0201000_49.l1).c.LJJIIZI = true;
                    removeLister.invoke();
                    return Boolean.FALSE;
                }
            }
            return Boolean.TRUE;
        }
        removeLister.invoke();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS93S0201000_49 aLambdaS93S0201000_49, Object obj) {
        C1E4P c1e4p;
        C1E4P c1e4p2;
        C1E4P c1e4p3;
        Intrinsics.checkNotNullParameter((SpeechEngine) obj, "<unused var>");
        GiftSpeechSdkManager giftSpeechSdkManager = (GiftSpeechSdkManager) aLambdaS93S0201000_49.l1;
        int i = aLambdaS93S0201000_49.i2;
        byte[] bArr = (byte[]) aLambdaS93S0201000_49.l0;
        giftSpeechSdkManager.getClass();
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str = new String(bArr, Charsets.UTF_8);
        if (i != 1201) {
            if (i != 1204) {
                if (i != 1600) {
                    switch (i) {
                        case 1001:
                            C468180IHl c468180IHl = giftSpeechSdkManager.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("(MESSAGE_TYPE_ENGINE_START) req = ");
                            sb.append(str);
                            c468180IHl.LIZJ("onSdkMessage", StringBuilderCache.release(sb));
                            C1E4P c1e4p4 = giftSpeechSdkManager.LJ;
                            if (c1e4p4 != null) {
                                c1e4p4.LIZIZ(str);
                                break;
                            }
                            break;
                        case 1002:
                            C468180IHl c468180IHl2 = giftSpeechSdkManager.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("(MESSAGE_TYPE_ENGINE_STOP) req = ");
                            sb2.append(str);
                            c468180IHl2.LIZJ("onSdkMessage", StringBuilderCache.release(sb2));
                            C1E4P c1e4p5 = giftSpeechSdkManager.LJ;
                            if (c1e4p5 != null) {
                                c1e4p5.LJFF(str);
                                break;
                            }
                            break;
                        case 1003:
                            C468180IHl c468180IHl3 = giftSpeechSdkManager.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("((MESSAGE_TYPE_ENGINE_ERROR, ");
                            sb3.append(str);
                            sb3.append("))");
                            c468180IHl3.LIZIZ("onSdkMessage", StringBuilderCache.release(sb3), null);
                            ASRResult aSRResultLJ = giftSpeechSdkManager.LJ(str);
                            if (aSRResultLJ != null && (c1e4p3 = giftSpeechSdkManager.LJ) != null) {
                                c1e4p3.LIZLLL(aSRResultLJ);
                                break;
                            }
                            break;
                    }
                } else {
                    C1E4P c1e4p6 = giftSpeechSdkManager.LJ;
                    if (c1e4p6 != null) {
                        Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str);
                        if (floatOrNull != null) {
                            floatOrNull.floatValue();
                        }
                        c1e4p6.LJI();
                    }
                }
            } else {
                C468180IHl c468180IHl4 = giftSpeechSdkManager.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("((MESSAGE_TYPE_FINAL_RESULT, ");
                sb4.append(str);
                sb4.append("))");
                c468180IHl4.LIZJ("onSdkMessage", StringBuilderCache.release(sb4));
                ASRResult aSRResultLJ2 = giftSpeechSdkManager.LJ(str);
                if (aSRResultLJ2 != null && (c1e4p2 = giftSpeechSdkManager.LJ) != null) {
                    c1e4p2.LIZJ(aSRResultLJ2);
                }
            }
        } else {
            C468180IHl c468180IHl5 = giftSpeechSdkManager.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("(MESSAGE_TYPE_PARTIAL_RESULT) req = ");
            sb5.append(str);
            c468180IHl5.LIZJ("onSdkMessage", StringBuilderCache.release(sb5));
            ASRResult aSRResultLJ3 = giftSpeechSdkManager.LJ(str);
            if (aSRResultLJ3 != null && (c1e4p = giftSpeechSdkManager.LJ) != null) {
                c1e4p.LIZJ(aSRResultLJ3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fb, code lost:
    
        r15.add(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144 A[Catch: all -> 0x01cf, PHI: r4
      0x0144: PHI (r4v3 boolean) = (r4v1 boolean), (r4v0 boolean) binds: [B:70:0x0121, B:77:0x0142] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:46:0x00bd, B:47:0x00c6, B:49:0x00cc, B:51:0x00d9, B:52:0x00e1, B:54:0x00e7, B:58:0x00fb, B:59:0x00ff, B:61:0x010d, B:72:0x0124, B:74:0x0130, B:76:0x0140, B:78:0x0144, B:80:0x0153, B:84:0x0169, B:85:0x016d, B:86:0x0176, B:88:0x017c, B:89:0x018a, B:91:0x0192, B:92:0x0196, B:94:0x01a5, B:99:0x01c8, B:95:0x01b6, B:97:0x01ba, B:83:0x0164, B:79:0x014c, B:64:0x0112, B:66:0x011a), top: B:106:0x00bd }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS93S0201000_49 r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS93S0201000_49.invoke$1(kotlin.jvm.internal.ALambdaS93S0201000_49, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0201000_49(GiftSpeechSdkManager giftSpeechSdkManager, int i, byte[] bArr, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = giftSpeechSdkManager;
        this.i2 = i;
        this.l0 = bArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0201000_49(SearchListAdapter searchListAdapter, int i, UIComponent uIComponent, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = searchListAdapter;
        this.i2 = i;
        this.l0 = uIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS93S0201000_49(MusicChartSessionCache musicChartSessionCache, MusicChartSessionCache musicChartSessionCache2, int i, InterfaceC2281931EDk<?> interfaceC2281931EDk) {
        super(1);
        this.$t = interfaceC2281931EDk;
        this.l1 = musicChartSessionCache;
        this.i2 = musicChartSessionCache2;
        this.l0 = i;
    }
}
