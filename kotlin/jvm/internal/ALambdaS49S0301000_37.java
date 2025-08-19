package kotlin.jvm.internal;

import X.C1868950ycs;
import X.C1870960yg7;
import X.C1872220yi9;
import X.C1872450yiW;
import X.C1879590yu2;
import X.C1900810zSG;
import X.C1901110zSk;
import X.C1901140zSn;
import X.C1901160zSp;
import X.InterfaceC1901150zSo;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.live.liveinteract.animation.glflymic.GLMicSeatAnimationTasklet;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.view.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.LivePhotoComposer;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class ALambdaS49S0301000_37 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0301000_37(int i, InterfaceC1901150zSo interfaceC1901150zSo, C1901160zSp c1901160zSp, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.l1 = interfaceC1901150zSo;
        this.l2 = c1901160zSp;
        this.l0 = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS49S0301000_37 aLambdaS49S0301000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ((AlbumAutoFilmChosenResultImpl) aLambdaS49S0301000_37.l2).LJ(creativeMobEvent);
        creativeMobEvent.appendParam("retry_times", aLambdaS49S0301000_37.i3);
        creativeMobEvent.appendParam("video_cnt", ((Ref.IntRef) aLambdaS49S0301000_37.l1).element);
        creativeMobEvent.appendParam("pic_cnt", ((Ref.IntRef) aLambdaS49S0301000_37.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS49S0301000_37 aLambdaS49S0301000_37, Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        String dst = (String) obj;
        Intrinsics.checkNotNullParameter(dst, "dst");
        Array.set(((Field) aLambdaS49S0301000_37.l1).get(aLambdaS49S0301000_37.l0), aLambdaS49S0301000_37.i3, dst);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStringMark arrayFields this[index]  = ");
        sb.append(((Object[]) aLambdaS49S0301000_37.l2)[aLambdaS49S0301000_37.i3]);
        sb.append(" set ");
        sb.append(dst);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S0301000_37 aLambdaS49S0301000_37, Object obj) {
        int iHashCode;
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("slice_action_handler");
        slcLogBuilder.LIZJ = (Throwable) aLambdaS49S0301000_37.l1;
        StringBuilder sb = new StringBuilder();
        sb.append(((SlcTemplateContext) aLambdaS49S0301000_37.l2).getTemplateName());
        sb.append('(');
        sb.append(aLambdaS49S0301000_37.i3);
        sb.append("): handler(");
        ISlcActionHandler iSlcActionHandler = (ISlcActionHandler) aLambdaS49S0301000_37.l0;
        if (iSlcActionHandler != null) {
            iHashCode = iSlcActionHandler.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(')');
        slcLogBuilder.setMsg(sb.toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS49S0301000_37 aLambdaS49S0301000_37, Object obj) {
        TempoUnit value = (TempoUnit) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        int i = C1872220yi9.LIZ[value.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((Ref.FloatRef) aLambdaS49S0301000_37.l2).element += (float) ((value.LIZ / 100) * aLambdaS49S0301000_37.i3 * ((Ref.DoubleRef) aLambdaS49S0301000_37.l1).element);
            }
        } else {
            ((Ref.FloatRef) aLambdaS49S0301000_37.l2).element += C1868950ycs.LIZJ(Double.valueOf(value.LIZ * ((Ref.DoubleRef) aLambdaS49S0301000_37.l0).element));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS49S0301000_37 aLambdaS49S0301000_37, Object obj) {
        AVMusic aVMusic;
        List list = (List) obj;
        if (list != null && !list.isEmpty()) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                C1900810zSG.LJIIIIZZ((AVMusic) it.next());
            }
            List<? extends AVMusic> listLIZ = C1901110zSk.LIZ(aLambdaS49S0301000_37.i3, mutableList, true);
            InterfaceC1901150zSo interfaceC1901150zSo = (InterfaceC1901150zSo) aLambdaS49S0301000_37.l1;
            if (interfaceC1901150zSo != null) {
                interfaceC1901150zSo.LIZJ(listLIZ);
            }
            C1901160zSp c1901160zSp = (C1901160zSp) aLambdaS49S0301000_37.l2;
            Context context = (Context) aLambdaS49S0301000_37.l0;
            if (listLIZ != null) {
                aVMusic = listLIZ.get(0);
            } else {
                aVMusic = null;
            }
            InterfaceC1901150zSo interfaceC1901150zSo2 = (InterfaceC1901150zSo) aLambdaS49S0301000_37.l1;
            c1901160zSp.getClass();
            C1879590yu2.LIZJ(context, aVMusic, new C1901140zSn(interfaceC1901150zSo2, c1901160zSp, false));
        } else {
            InterfaceC1901150zSo interfaceC1901150zSo3 = (InterfaceC1901150zSo) aLambdaS49S0301000_37.l1;
            if (interfaceC1901150zSo3 != null) {
                interfaceC1901150zSo3.LJII();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS49S0301000_37 aLambdaS49S0301000_37, Object obj) throws IllegalAccessException, IllegalArgumentException {
        String dst = (String) obj;
        Intrinsics.checkNotNullParameter(dst, "dst");
        Object obj2 = ((Field) aLambdaS49S0301000_37.l1).get(aLambdaS49S0301000_37.l0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.util.List<kotlin.String>");
        ((List) obj2).set(aLambdaS49S0301000_37.i3, dst);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStringMark javaListFields this[index]  = ");
        sb.append(((List) aLambdaS49S0301000_37.l2).get(aLambdaS49S0301000_37.i3));
        sb.append(" set ");
        sb.append(dst);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS49S0301000_37 aLambdaS49S0301000_37, Object obj) throws IllegalAccessException, IllegalArgumentException {
        String dst = (String) obj;
        Intrinsics.checkNotNullParameter(dst, "dst");
        Object obj2 = ((Field) aLambdaS49S0301000_37.l1).get(aLambdaS49S0301000_37.l0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
        TypeIntrinsics.asMutableList(obj2).set(aLambdaS49S0301000_37.i3, dst);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStringMark kotlinListFields this[index]  = ");
        sb.append(((List) aLambdaS49S0301000_37.l2).get(aLambdaS49S0301000_37.i3));
        sb.append(" set ");
        sb.append(dst);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS49S0301000_37 aLambdaS49S0301000_37, Object obj) {
        View view;
        TempoView tempoViewLIZJ;
        com.bytedance.locallife.tempo2.widget.TempoUnit value = (com.bytedance.locallife.tempo2.widget.TempoUnit) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        int i = C1872450yiW.LIZ[value.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (view = (View) ((WeakReference) aLambdaS49S0301000_37.l2).get()) != null && (tempoViewLIZJ = ExtKt.LIZJ(view)) != null) {
                    Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS49S0301000_37.l1;
                    Ref.DoubleRef doubleRef = (Ref.DoubleRef) aLambdaS49S0301000_37.l0;
                    if (tempoViewLIZJ.getChildAt(0) != null) {
                        floatRef.element += (float) ((value.LIZ / 100.0f) * r5.getWidth() * doubleRef.element);
                    }
                }
            } else {
                ((Ref.FloatRef) aLambdaS49S0301000_37.l1).element += (float) ((value.LIZ / 100) * aLambdaS49S0301000_37.i3 * ((Ref.DoubleRef) aLambdaS49S0301000_37.l0).element);
            }
        } else {
            ((Ref.FloatRef) aLambdaS49S0301000_37.l1).element += C1870960yg7.LIZLLL(Double.valueOf(value.LIZ * ((Ref.DoubleRef) aLambdaS49S0301000_37.l0).element));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS49S0301000_37 aLambdaS49S0301000_37, Object obj) {
        String effect_id;
        LivePhotoComposer livePhoto = (LivePhotoComposer) obj;
        Intrinsics.checkNotNullParameter(livePhoto, "$this$livePhoto");
        livePhoto.setVideoPath(((ClipComposer) aLambdaS49S0301000_37.l2).getFileUrl());
        livePhoto.setVideoWidth(((ClipComposer) aLambdaS49S0301000_37.l2).getOriginWidth());
        livePhoto.setVideoHeight(((ClipComposer) aLambdaS49S0301000_37.l2).getOriginHeight());
        livePhoto.setVideoDuration(((ClipComposer) aLambdaS49S0301000_37.l2).getDuration());
        livePhoto.setVideoRotation(((ClipComposer) aLambdaS49S0301000_37.l2).getOriginRotation());
        livePhoto.setCoverPresentTimestampUS(Long.valueOf(((LivePhotoModel) aLambdaS49S0301000_37.l1).getCurrentMotionPhotoDuration()));
        livePhoto.setPhotoPath(((ClipComposer) aLambdaS49S0301000_37.l0).getFileUrl());
        livePhoto.setPhotoWidth(((ClipComposer) aLambdaS49S0301000_37.l0).getOriginWidth());
        livePhoto.setPhotoHeight(((ClipComposer) aLambdaS49S0301000_37.l0).getOriginHeight());
        livePhoto.setPhotoRotation(((ClipComposer) aLambdaS49S0301000_37.l0).getOriginRotation());
        Effect effect = ((LivePhotoModel) aLambdaS49S0301000_37.l1).getEffect();
        String unzipPath = null;
        if (effect != null) {
            effect_id = effect.getEffect_id();
        } else {
            effect_id = null;
        }
        livePhoto.setEffectId(effect_id);
        Effect effect2 = ((LivePhotoModel) aLambdaS49S0301000_37.l1).getEffect();
        if (effect2 != null) {
            unzipPath = effect2.getUnzipPath();
        }
        livePhoto.setEffectPath(unzipPath);
        livePhoto.setMode(LivePhotoMode.LIVE.getModeValue());
        livePhoto.setVersion(aLambdaS49S0301000_37.i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS49S0301000_37 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS49S0301000_37.invoke$1(kotlin.jvm.internal.ALambdaS49S0301000_37, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS49S0301000_37(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.DoubleRef doubleRef, int i, WeakReference<View> weakReference) {
        super(1);
        this.$t = weakReference;
        this.l1 = floatRef;
        this.l0 = floatRef2;
        this.i3 = doubleRef;
        this.l2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0301000_37(Ref.FloatRef floatRef, Ref.DoubleRef doubleRef, int i, Ref.DoubleRef doubleRef2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = floatRef;
        this.l0 = doubleRef;
        this.i3 = i;
        this.l1 = doubleRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0301000_37(Field field, Object obj, int i, Object[] objArr, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = field;
        this.l0 = obj;
        this.i3 = i;
        this.l2 = objArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0301000_37(ClipComposer clipComposer, LivePhotoModel livePhotoModel, ClipComposer clipComposer2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = clipComposer;
        this.l1 = livePhotoModel;
        this.l0 = clipComposer2;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0301000_37(AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl, int i, Ref.IntRef intRef, Ref.IntRef intRef2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = albumAutoFilmChosenResultImpl;
        this.i3 = i;
        this.l1 = intRef;
        this.l0 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS49S0301000_37(GLMicSeatAnimationTasklet gLMicSeatAnimationTasklet, GLMicSeatAnimationTasklet gLMicSeatAnimationTasklet2, Map<String, List<Integer>> map, EPointF ePointF, int i) {
        super(1);
        this.$t = i;
        this.l2 = gLMicSeatAnimationTasklet;
        this.l1 = gLMicSeatAnimationTasklet2;
        this.l0 = map;
        this.i3 = ePointF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS49S0301000_37(Field field, Field field2, Object obj, int i, List<?> list) {
        super(1);
        this.$t = list;
        this.l1 = field;
        this.l0 = field2;
        this.i3 = obj;
        this.l2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0301000_37(SlcTemplateContext slcTemplateContext, Throwable th, int i, ISlcActionHandler iSlcActionHandler, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = slcTemplateContext;
        this.l1 = th;
        this.i3 = i;
        this.l0 = iSlcActionHandler;
    }
}
