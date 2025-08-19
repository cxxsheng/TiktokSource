package kotlin.jvm.internal;

import X.AbstractC1022410cbU;
import X.C0I33;
import X.C0MAG;
import X.C0MAK;
import X.C0MAV;
import X.C1FVE;
import X.C1FVF;
import X.C2322461Fon;
import X.C743850Szs;
import X.InterfaceC1005100c9Z;
import X.InterfaceC1370420len;
import X.InterfaceC1790950wb4;
import X.InterfaceC568000M9j;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView;
import com.bytedance.creativex.mediaimport.preview.internal.main.PreviewView;
import com.bytedance.ies.hunter.anniex.biz.HunterBizPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.bubble.ability.HomeTabTabBubbleAbility;
import com.ss.android.ugc.aweme.homepage.bubble.ability.listener.FailType;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes47.dex */
public class ALambdaS358S0300000_50 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS358S0300000_50 aLambdaS358S0300000_50, Object obj, Object obj2) {
        String latch = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(latch, "latch");
        C2322461Fon.LIZ(((HunterBizPlugin) aLambdaS358S0300000_50.l1).LIZIZ(), latch, jLongValue);
        AnnieX.LJIIIIZZ(AnnieX.INSTANCE, (Context) aLambdaS358S0300000_50.l0, (Uri) aLambdaS358S0300000_50.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS358S0300000_50 aLambdaS358S0300000_50, Object obj, Object obj2) {
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((HomeTabTabBubbleAbility) aLambdaS358S0300000_50.l2).LJI((AbstractC1022410cbU) aLambdaS358S0300000_50.l0, (InterfaceC1005100c9Z) aLambdaS358S0300000_50.l1, interfaceC1790950wb4);
        } else {
            InterfaceC1005100c9Z interfaceC1005100c9Z = (InterfaceC1005100c9Z) aLambdaS358S0300000_50.l1;
            if (interfaceC1005100c9Z != null) {
                interfaceC1005100c9Z.onFail(FailType.BUBBLE_VERIFY_FAILED.getMessage());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS358S0300000_50 aLambdaS358S0300000_50, Object obj, Object obj2) {
        String e = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(e, "e");
        Disposable disposableRemove = ((TextTemplateEffectHelper) aLambdaS358S0300000_50.l2).LJ.remove(((Effect) aLambdaS358S0300000_50.l0).getEffectId());
        if (disposableRemove != null) {
            disposableRemove.dispose();
        }
        Function2 function2 = (Function2) aLambdaS358S0300000_50.l1;
        if (function2 != null) {
            function2.invoke(e, Integer.valueOf(iIntValue));
        }
        TextTemplateEffectHelper textTemplateEffectHelper = (TextTemplateEffectHelper) aLambdaS358S0300000_50.l2;
        String effectId = ((Effect) aLambdaS358S0300000_50.l0).getEffectId();
        long jCurrentTimeMillis = System.currentTimeMillis() - ((TextTemplateEffectHelper) aLambdaS358S0300000_50.l2).LIZLLL;
        textTemplateEffectHelper.getClass();
        TextTemplateEffectHelper.LJIIJ(jCurrentTimeMillis, e, effectId, "text_template_download_res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS358S0300000_50 aLambdaS358S0300000_50, Object obj, Object obj2) {
        String e = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(e, "e");
        Disposable disposableRemove = ((TextTemplateEffectHelper) aLambdaS358S0300000_50.l2).LJ.remove(((Effect) aLambdaS358S0300000_50.l0).getEffectId());
        if (disposableRemove != null) {
            disposableRemove.dispose();
        }
        Function1 function1 = (Function1) aLambdaS358S0300000_50.l1;
        if (function1 != null) {
            function1.invoke(e);
        }
        TextTemplateEffectHelper textTemplateEffectHelper = (TextTemplateEffectHelper) aLambdaS358S0300000_50.l2;
        String effectId = ((Effect) aLambdaS358S0300000_50.l0).getEffectId();
        long jCurrentTimeMillis = System.currentTimeMillis() - ((TextTemplateEffectHelper) aLambdaS358S0300000_50.l2).LIZLLL;
        textTemplateEffectHelper.getClass();
        TextTemplateEffectHelper.LJIIJ(jCurrentTimeMillis, e, effectId, "text_template_download_res");
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadError: ");
        sb.append(e);
        sb.append(" errorCode: ");
        sb.append(iIntValue);
        c743850Szs.LJIIL("downloadNewTextTemplateResource", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS358S0300000_50 aLambdaS358S0300000_50, Object obj, Object obj2) {
        Function1<? super InterfaceC568000M9j, ? extends View> function1;
        ALambdaS589S0200000_13 aLambdaS589S0200000_13;
        BasePreviewPageView c1fve;
        Function1<? super InterfaceC568000M9j, ? extends View> function12;
        ALambdaS589S0200000_13 aLambdaS589S0200000_132;
        ((Number) obj).intValue();
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        int i = C0I33.LIZ[data.getType().ordinal()];
        C0MAV<InterfaceC568000M9j> c0mavLIZJ = null;
        if (i != 1) {
            if (i == 2) {
                PreviewView previewView = (PreviewView) aLambdaS358S0300000_50.l2;
                ViewGroup content = (ViewGroup) aLambdaS358S0300000_50.l0;
                List<C0MAK<InterfaceC568000M9j>> enterInterceptors = previewView.LJ;
                if (previewView.LIZLLL.LIZLLL && (function12 = previewView.LJIJI) != null) {
                    aLambdaS589S0200000_132 = new ALambdaS589S0200000_13((Function1) function12, (Function1<? super InterfaceC568000M9j, ? extends View>) previewView, (PreviewView) 1);
                } else {
                    aLambdaS589S0200000_132 = null;
                }
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(enterInterceptors, "enterInterceptors");
                Context context = content.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                LifecycleOwner lifecycleOwner = previewView.LIZIZ;
                C0MAG<InterfaceC568000M9j> c0mag = previewView.LIZJ;
                if (c0mag != null) {
                    c0mavLIZJ = c0mag.LIZJ();
                }
                c1fve = new C1FVF(context, lifecycleOwner, c0mavLIZJ, enterInterceptors, aLambdaS589S0200000_132, previewView.LIZLLL.LJII.LIZIZ, new ALambdaS881S0100000_50(previewView, 71));
                c1fve.LJIIIZ();
                c1fve.LJIJ(data);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            PreviewView previewView2 = (PreviewView) aLambdaS358S0300000_50.l2;
            ViewGroup content2 = (ViewGroup) aLambdaS358S0300000_50.l0;
            List<C0MAK<InterfaceC568000M9j>> enterInterceptors2 = previewView2.LJ;
            if (previewView2.LIZLLL.LIZLLL && (function1 = previewView2.LJIJI) != null) {
                aLambdaS589S0200000_13 = new ALambdaS589S0200000_13((Function1) function1, (Function1<? super InterfaceC568000M9j, ? extends View>) previewView2, (PreviewView) 1);
            } else {
                aLambdaS589S0200000_13 = null;
            }
            Intrinsics.checkNotNullParameter(content2, "content");
            Intrinsics.checkNotNullParameter(enterInterceptors2, "enterInterceptors");
            Context context2 = content2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LifecycleOwner lifecycleOwner2 = previewView2.LIZIZ;
            C0MAG<InterfaceC568000M9j> c0mag2 = previewView2.LIZJ;
            if (c0mag2 != null) {
                c0mavLIZJ = c0mag2.LIZJ();
            }
            c1fve = new C1FVE(context2, lifecycleOwner2, c0mavLIZJ, enterInterceptors2, aLambdaS589S0200000_13, previewView2.LIZLLL.LJII.LIZJ);
            c1fve.LJIIIZ();
            c1fve.LJIJ(data);
        }
        ((Function1) aLambdaS358S0300000_50.l1).invoke(c1fve);
        return c1fve;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS358S0300000_50(AbstractC1022410cbU abstractC1022410cbU, HomeTabTabBubbleAbility homeTabTabBubbleAbility, InterfaceC1005100c9Z interfaceC1005100c9Z, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC1022410cbU;
        this.l2 = homeTabTabBubbleAbility;
        this.l1 = interfaceC1005100c9Z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS358S0300000_50(HunterBizPlugin hunterBizPlugin, Context context, Uri uri, int i) {
        super(2);
        this.$t = i;
        this.l1 = hunterBizPlugin;
        this.l0 = context;
        this.l2 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS358S0300000_50(PreviewView previewView, PreviewView previewView2, ViewGroup viewGroup, Function1<? super InterfaceC1370420len<InterfaceC568000M9j>, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = previewView;
        this.l0 = previewView2;
        this.l1 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS358S0300000_50(TextTemplateEffectHelper textTemplateEffectHelper, TextTemplateEffectHelper textTemplateEffectHelper2, Effect effect, Function1<? super String, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = textTemplateEffectHelper;
        this.l0 = textTemplateEffectHelper2;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS358S0300000_50(TextTemplateEffectHelper textTemplateEffectHelper, TextTemplateEffectHelper textTemplateEffectHelper2, Effect effect, Function2<? super String, ? super Integer, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l2 = textTemplateEffectHelper;
        this.l0 = textTemplateEffectHelper2;
        this.l1 = effect;
    }
}
