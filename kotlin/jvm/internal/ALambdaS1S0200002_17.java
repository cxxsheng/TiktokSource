package kotlin.jvm.internal;

import X.C0T36;
import X.C1371380lgL;
import X.C730390SeA;
import X.C733480Sj9;
import X.C734170SkG;
import X.C734630Sl0;
import X.C734640Sl1;
import android.graphics.Typeface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditComponent;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS1S0200002_17 extends Lambda implements Function0 {
    public final int $t;
    public float f2;
    public float f3;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0200002_17 aLambdaS1S0200002_17) {
        C733480Sj9 c733480Sj9G31 = ((InfoStickerEditComponent) aLambdaS1S0200002_17.l1).D0().g31(((StickerItemModel) aLambdaS1S0200002_17.l0).uuid);
        if (c733480Sj9G31 != null) {
            float f = aLambdaS1S0200002_17.f2;
            float f2 = aLambdaS1S0200002_17.f3;
            c733480Sj9G31.LLFFF(f);
            c733480Sj9G31.LLFII(f2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0200002_17 aLambdaS1S0200002_17) {
        boolean zLIZIZ;
        int i;
        C734640Sl1 c734640Sl1 = (C734640Sl1) aLambdaS1S0200002_17.l1;
        if (c734640Sl1 != null) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) aLambdaS1S0200002_17.l0;
            float f = aLambdaS1S0200002_17.f3;
            float f2 = aLambdaS1S0200002_17.f2;
            int i2 = 0;
            c734640Sl1.setVisibility(0);
            Object objFromJson = null;
            c734640Sl1.setBackground(null);
            c734640Sl1.setRotation(nLETrackSlot.LJIIIZ());
            float fLJIIL = nLETrackSlot.LJIIL() * f;
            float f3 = 2;
            c734640Sl1.setTranslationX(fLJIIL / f3);
            c734640Sl1.setTranslationY(((-nLETrackSlot.LJIILIIL()) * f2) / f3);
            String extra = nLETrackSlot.getExtra("text_content_list");
            if (extra == null) {
                extra = "";
            }
            if (!Intrinsics.areEqual(extra, c734640Sl1.a.LIZIZ)) {
                C734630Sl0 c734630Sl0 = c734640Sl1.a;
                c734630Sl0.getClass();
                c734630Sl0.LIZIZ = extra;
                Type type = new TypeToken<List<? extends String>>() { // from class: X.01mi
                }.getType();
                Gson gson = GsonUtil.LIZIZ;
                if (gson != null) {
                    try {
                        objFromJson = gson.fromJson(extra, type);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.ut.GsonUtil", "fj", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                List<String> arrayList = (List) objFromJson;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                c734630Sl0.LIZLLL = arrayList;
            }
            C734630Sl0 c734630Sl02 = c734640Sl1.a;
            float measuredWidth = c734640Sl1.getMeasuredWidth() / 2.0f;
            float measuredHeight = c734640Sl1.getMeasuredHeight() / 2.0f;
            C734170SkG c734170SkG = c734640Sl1.b;
            c734170SkG.LIZIZ = nLETrackSlot.LJIIJ();
            c734170SkG.LIZJ = C730390SeA.LJ(nLETrackSlot);
            c734170SkG.LJFF = C730390SeA.LIZIZ(nLETrackSlot);
            c734170SkG.LJII = C730390SeA.LJFF(nLETrackSlot);
            c734170SkG.LIZLLL = C730390SeA.LIZJ(nLETrackSlot);
            String extra2 = nLETrackSlot.getExtra("font_file_name");
            C0T36.LJIIIIZZ().getClass();
            Typeface typefaceLJIIJ = C0T36.LJIIJ(extra2);
            if (typefaceLJIIJ != null) {
                c734170SkG.LJI = typefaceLJIIJ;
            }
            C0T36.LJIIIIZZ().getClass();
            Pair pairLJFF = C0T36.LJFF(extra2);
            if (pairLJFF != null) {
                C1371380lgL c1371380lgL = (C1371380lgL) pairLJFF.getSecond();
                if (c1371380lgL != null) {
                    zLIZIZ = c1371380lgL.LIZIZ();
                } else {
                    zLIZIZ = false;
                }
                c734170SkG.LJ = zLIZIZ;
                C1371380lgL c1371380lgL2 = (C1371380lgL) pairLJFF.getSecond();
                if (c1371380lgL2 != null) {
                    i = c1371380lgL2.LJII;
                } else {
                    i = 0;
                }
                c734170SkG.LJIIJ = i;
                C1371380lgL c1371380lgL3 = (C1371380lgL) pairLJFF.getSecond();
                if (c1371380lgL3 != null) {
                    i2 = c1371380lgL3.LJIIIIZZ;
                }
                c734170SkG.LJIIJJI = i2;
            }
            c734630Sl02.LIZIZ(measuredWidth, measuredHeight, c734170SkG);
            c734640Sl1.requestLayout();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0200002_17(C734640Sl1 c734640Sl1, NLETrackSlot nLETrackSlot, float f, float f2, int i) {
        super(0);
        this.$t = i;
        this.l1 = c734640Sl1;
        this.l0 = nLETrackSlot;
        this.f3 = f;
        this.f2 = f2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0200002_17(InfoStickerEditComponent infoStickerEditComponent, StickerItemModel stickerItemModel, float f, float f2, int i) {
        super(0);
        this.$t = i;
        this.l1 = infoStickerEditComponent;
        this.l0 = stickerItemModel;
        this.f2 = f;
        this.f3 = f2;
    }
}
