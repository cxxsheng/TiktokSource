package kotlin.jvm.internal;

import X.AbstractC1735650v9s;
import X.C1734760v8R;
import X.C1735270v9G;
import X.C1735370v9Q;
import X.C1735380v9R;
import X.C1735390v9S;
import X.C1735560v9j;
import X.C1735580v9l;
import X.C1735700v9x;
import X.C1744480vO7;
import X.C1744520vOB;
import X.C1744590vOI;
import X.C1744610vOK;
import X.C1748690vUu;
import X.C1866710yZG;
import X.C1900090zR6;
import X.C551910Ldy;
import X.InterfaceC558370LoO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiDataRepository;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiUselessKeywordCacheManager;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch.EmojisResponse;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.MultimediaSendLogger;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptPhotoMediaFileUploader;
import com.ss.android.ugc.aweme.im.sdk.model.AutoEmojiIntervene;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS4S1410000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1410000_34 aLambdaS4S1410000_34, Object obj) {
        String str;
        long jLongValue;
        Pair pair = (Pair) obj;
        if (pair != null) {
            str = (String) pair.getFirst();
            jLongValue = ((Number) pair.getSecond()).longValue();
        } else {
            str = null;
            jLongValue = 0;
        }
        if (!C1900090zR6.LIZ(str)) {
            str = aLambdaS4S1410000_34.s0;
        }
        MultimediaSendLogger multimediaSendLogger = MultimediaSendLogger.LIZ;
        C1744590vOI c1744590vOI = new C1744590vOI((C1744610vOK) aLambdaS4S1410000_34.l2);
        multimediaSendLogger.getClass();
        MultimediaSendLogger.LIZJ(c1744590vOI);
        EncryptPhotoMediaFileUploader encryptPhotoMediaFileUploader = (EncryptPhotoMediaFileUploader) aLambdaS4S1410000_34.l4;
        String str2 = aLambdaS4S1410000_34.s0;
        C1744520vOB c1744520vOB = (C1744520vOB) ((C1744480vO7) aLambdaS4S1410000_34.l3);
        InterfaceC558370LoO interfaceC558370LoO = (InterfaceC558370LoO) aLambdaS4S1410000_34.l1;
        boolean z = aLambdaS4S1410000_34.z5;
        encryptPhotoMediaFileUploader.getClass();
        EncryptPhotoMediaFileUploader.LIZLLL(str2, str, c1744520vOB, interfaceC558370LoO, z, jLongValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1410000_34 aLambdaS4S1410000_34, Object obj) {
        List<C1734760v8R> arrayList;
        String str;
        boolean z;
        String str2;
        List<C1734760v8R> listLIZJ;
        String uri;
        C1735380v9R respWithSource = (C1735380v9R) obj;
        Intrinsics.checkNotNullParameter(respWithSource, "respWithSource");
        AbstractC1735650v9s dataSource = respWithSource.LIZIZ;
        EmojisResponse emojisResponse = respWithSource.LIZ;
        if (emojisResponse != null) {
            int i = !Intrinsics.areEqual(dataSource, C1735700v9x.LIZ) ? 1 : 0;
            C1735390v9S c1735390v9SLJJLIIIJLLLLLLLZ = emojisResponse.LJJLIIIJLLLLLLLZ();
            if (c1735390v9SLJJLIIIJLLLLLLLZ != null) {
                C551910Ldy c551910Ldy = (C551910Ldy) aLambdaS4S1410000_34.l2;
                C1735270v9G c1735270v9G = (C1735270v9G) aLambdaS4S1410000_34.l1;
                List<C1734760v8R> listLIZJ2 = c1735390v9SLJJLIIIJLLLLLLLZ.LIZJ();
                if (listLIZJ2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (C1734760v8R c1734760v8R : listLIZJ2) {
                        UrlModel urlModelLJFF = c1734760v8R.LJFF();
                        if (urlModelLJFF == null || (uri = urlModelLJFF.getUri()) == null || uri.length() == 0) {
                            arrayList2.add(c1734760v8R);
                        }
                    }
                    if (C1748690vUu.LIZIZ(arrayList2) && (listLIZJ = c1735390v9SLJJLIIIJLLLLLLLZ.LIZJ()) != null) {
                        listLIZJ.removeAll(arrayList2);
                    }
                }
                List<C1734760v8R> listLIZJ3 = c1735390v9SLJJLIIIJLLLLLLLZ.LIZJ();
                if (listLIZJ3 != null) {
                    for (C1734760v8R c1734760v8R2 : listLIZJ3) {
                        c1734760v8R2.LJIIL = c551910Ldy.LIZ;
                        c1734760v8R2.LJIILIIL = c551910Ldy.LJ;
                        c1734760v8R2.LJIILLIIL = c551910Ldy.LJI;
                        BaseResponse.ServerTimeExtra serverTimeExtra = emojisResponse.extra;
                        if (serverTimeExtra == null || (str2 = serverTimeExtra.logid) == null) {
                            str2 = "";
                        }
                        c1734760v8R2.LJIIZILJ = str2;
                        c1734760v8R2.LJIJ = i;
                    }
                }
                if (dataSource instanceof C1735580v9l) {
                    c1735390v9SLJJLIIIJLLLLLLLZ.LIZLLL();
                }
                c1735390v9SLJJLIIIJLLLLLLLZ.LIZ();
                c551910Ldy.getClass();
                c1735270v9G.LJFF = c1735390v9SLJJLIIIJLLLLLLLZ.LIZ();
                c1735270v9G.LJI = c1735390v9SLJJLIIIJLLLLLLLZ.LIZIZ();
            }
            C1735390v9S c1735390v9SLJJLIIIJLLLLLLLZ2 = emojisResponse.LJJLIIIJLLLLLLLZ();
            if (c1735390v9SLJJLIIIJLLLLLLLZ2 == null || (arrayList = c1735390v9SLJJLIIIJLLLLLLLZ2.LIZJ()) == null) {
                arrayList = new ArrayList<>();
            }
            C1735370v9Q c1735370v9Q = (C1735370v9Q) aLambdaS4S1410000_34.l3;
            C551910Ldy c551910Ldy2 = (C551910Ldy) aLambdaS4S1410000_34.l2;
            String str3 = c551910Ldy2.LIZ;
            int i2 = c551910Ldy2.LJI;
            c1735370v9Q.getClass();
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            if (Intrinsics.areEqual(str3, c1735370v9Q.LJFF.LIZ) && c1735370v9Q.LIZJ == 0) {
                c1735370v9Q.LIZJ = System.currentTimeMillis();
                c1735370v9Q.LIZLLL = i2;
                c1735370v9Q.LJ = dataSource;
            }
            if (Intrinsics.areEqual(dataSource, C1735700v9x.LIZ)) {
                AutoEmojiDataRepository autoEmojiDataRepository = (AutoEmojiDataRepository) aLambdaS4S1410000_34.l4;
                String str4 = aLambdaS4S1410000_34.s0;
                autoEmojiDataRepository.getClass();
                if (Intrinsics.areEqual(str4, "associate_emoji")) {
                    if (!arrayList.isEmpty()) {
                        AutoEmojiCacheManager autoEmojiCacheManager = (AutoEmojiCacheManager) ((AutoEmojiDataRepository) aLambdaS4S1410000_34.l4).d.getValue();
                        C551910Ldy c551910Ldy3 = (C551910Ldy) aLambdaS4S1410000_34.l2;
                        c551910Ldy3.getClass();
                        autoEmojiCacheManager.LJII(c551910Ldy3, emojisResponse, arrayList, null, dataSource);
                    } else if (!aLambdaS4S1410000_34.z5 && Intrinsics.areEqual(aLambdaS4S1410000_34.s0, "associate_emoji") && !emojisResponse.LJJLIIJ() && emojisResponse.LJJLIIIJLJLI() == null) {
                        AutoEmojiUselessKeywordCacheManager.LIZLLL(((C551910Ldy) aLambdaS4S1410000_34.l2).LIZ, true);
                    }
                    Object value = ((AutoEmojiDataRepository) aLambdaS4S1410000_34.l4).d.getValue();
                    if (emojisResponse.LJJLIIIJLJLI() == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    AutoEmojiIntervene autoEmojiInterveneLJJLIIIJLJLI = emojisResponse.LJJLIIIJLJLI();
                    value.getClass();
                    IMResourceManager.LIZ.LJIIJJI(z, autoEmojiInterveneLJJLIIIJLJLI, "fetchData");
                }
            }
            if (Intrinsics.areEqual(aLambdaS4S1410000_34.s0, "associate_emoji")) {
                Pair[] pairArr = new Pair[3];
                if (!(!arrayList.isEmpty()) && !emojisResponse.LJJLIIJ() && emojisResponse.LJJLIIIJLJLI() == null) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                pairArr[0] = TuplesKt.to("has_result", str);
                pairArr[1] = TuplesKt.to("search_keyword_length", String.valueOf(((C551910Ldy) aLambdaS4S1410000_34.l2).LIZ.length()));
                pairArr[2] = TuplesKt.to("source", String.valueOf(C1735560v9j.LIZ(dataSource)));
                C1866710yZG.LJFF("auto_emoji_search_response", MapsKt__MapsKt.mapOf(pairArr));
            }
            return new Triple(arrayList, emojisResponse, dataSource);
        }
        throw new IllegalStateException("fetchDataWithCache,flatmap data haven't response");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1410000_34(C1735370v9Q c1735370v9Q, C551910Ldy c551910Ldy, AutoEmojiDataRepository autoEmojiDataRepository, String str, boolean z, C1735270v9G c1735270v9G, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1735370v9Q;
        this.l2 = c551910Ldy;
        this.l4 = autoEmojiDataRepository;
        this.s0 = str;
        this.z5 = z;
        this.l1 = c1735270v9G;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1410000_34(String str, C1744610vOK c1744610vOK, EncryptPhotoMediaFileUploader encryptPhotoMediaFileUploader, C1744480vO7 c1744480vO7, InterfaceC558370LoO interfaceC558370LoO, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c1744610vOK;
        this.l4 = encryptPhotoMediaFileUploader;
        this.l3 = c1744480vO7;
        this.l1 = interfaceC558370LoO;
        this.z5 = z;
    }
}
