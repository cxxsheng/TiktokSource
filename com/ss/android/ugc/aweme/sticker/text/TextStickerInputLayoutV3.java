package com.ss.android.ugc.aweme.sticker.text;

import X.AbstractC737950SqM;
import X.C0SZM;
import X.C0T36;
import X.C0T61;
import X.C0U3E;
import X.C0U3G;
import X.C0U4F;
import X.C0X6F;
import X.C0X6G;
import X.C0X6I;
import X.C0X72;
import X.C0X73;
import X.C0XNL;
import X.C1355040lFz;
import X.C1355080lG3;
import X.C1360360lOZ;
import X.C1360650lP2;
import X.C1361390lQE;
import X.C1361440lQJ;
import X.C1370970lfg;
import X.C1370980lfh;
import X.C1371290lgC;
import X.C1371380lgL;
import X.C1373670lk2;
import X.C1374850llw;
import X.C1386110m46;
import X.C1386130m48;
import X.C1473905j4;
import X.C1636250sZY;
import X.C1AAT;
import X.C1AAU;
import X.C1EHO;
import X.C288270BBm;
import X.C620802Nn;
import X.C676810QZw;
import X.C677900Qbh;
import X.C703150RbK;
import X.C703340Rbd;
import X.C732290ShE;
import X.C733600SjL;
import X.C733960Sjv;
import X.C734020Sk1;
import X.C734700Sl7;
import X.C736350Snm;
import X.C737920SqJ;
import X.C737940SqL;
import X.C737990SqQ;
import X.C738000SqR;
import X.C738060SqX;
import X.C738390Sr4;
import X.C738400Sr5;
import X.C744300T1l;
import X.C744620T2r;
import X.C744830T3m;
import X.C759160TjT;
import X.C847660X6z;
import X.InterfaceC1360550lOs;
import X.InterfaceC1360630lP0;
import X.InterfaceC1385060m2P;
import X.InterfaceC1385080m2R;
import X.InterfaceC1386040m3z;
import X.InterfaceC1386190m4E;
import X.InterfaceC1386200m4F;
import X.InterfaceC709600Rlj;
import X.InterfaceC734040Sk3;
import X.InterfaceC737870SqE;
import X.InterfaceC738130Sqe;
import X.InterfaceC744600T2p;
import Y.ACListenerS29S0200000_16;
import Y.ACListenerS30S0200000_17;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS54S0100000_17;
import Y.ATListenerS251S0000000_17;
import Y.ATListenerS626S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.template.v2.render.TextTemplateStickerRenderV2;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextSizeSlider;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.EnableVideoTemplateProceedEditOfOneClickFilmFix3250;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$4;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagModule;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerListView;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendViewDelegate;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.sticker.text.correction.TextErrorConstraintView;
import com.ss.android.ugc.aweme.sticker.widget.AVRtlViewPager;
import com.ss.android.ugc.aweme.textcorrection.ErrorTextDataRes;
import com.ss.android.ugc.aweme.textcorrection.Replacements;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectResult;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectionApi;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectionResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS119S0201000_29;
import kotlin.jvm.internal.ALambdaS205S1100000_29;
import kotlin.jvm.internal.ALambdaS31S0200100_17;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS74S2100000_29;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class TextStickerInputLayoutV3 extends BaseTextStickerInputLayoutV3 {
    public static final int P3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public C737990SqQ C1;
    public ImageView C2;
    public float C3;
    public ImageView G2;
    public float G3;
    public boolean H0;
    public C1361440lQJ H1;
    public ImageView H2;
    public float H3;
    public boolean L0;
    public C677900Qbh L1;
    public IEditDataDelegate N;

    /* renamed from: O, reason: collision with root package name */
    public VideoPublishEditModel f12831O;
    public final C0X73 P;
    public boolean P0;
    public C0X6I P1;
    public EditTextState P2;
    public TextCorrectResult Q;
    public TextErrorConstraintView R;
    public InterfaceC1386040m3z S;
    public View T;
    public MentionHash T1;
    public Integer T2;
    public TextView U;
    public TextView V;
    public View V0;
    public C0X6F V1;
    public final ArrayList<Function0<Unit>> V2;
    public View W;
    public TextSizeSlider b1;
    public C0X6G b2;
    public boolean g1;
    public View g2;
    public boolean o3;
    public C737940SqL p1;
    public View p2;
    public EffectCategoryModel u1;
    public View u2;
    public Effect v1;
    public DmtTextView v2;
    public Template x1;
    public DmtTextView x2;
    public C738000SqR y1;
    public DmtTextView y2;

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public int LJIJI(boolean z) {
        return R.layout.__res_0x7f0d031c;
    }

    public final C0X6G getCancel() {
        return this.b2;
    }

    public final EditTextState getCurEditState() {
        return this.P2;
    }

    public final Effect getCurEffect() {
        return this.v1;
    }

    public final EffectCategoryModel getCurrentCategoryResponse() {
        return this.u1;
    }

    public final IEditDataDelegate getEditData() {
        return this.N;
    }

    public final VideoPublishEditModel getEditModel() {
        return this.f12831O;
    }

    public final MentionHash getMentionHash() {
        return this.T1;
    }

    public final C0X6I getNewStyle() {
        return this.P1;
    }

    public final C677900Qbh getStyle() {
        return this.L1;
    }

    public final C0X6F getTabTitle() {
        return this.V1;
    }

    public final Template getTemplate() {
        return this.x1;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class EditTextState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EditTextState[] $VALUES;
        public static final EditTextState DISPLAY;
        public static final EditTextState GONE;
        public static final EditTextState INPUT;

        public static EnumEntries<EditTextState> getEntries() {
            return $ENTRIES;
        }

        public static EditTextState[] values() {
            return (EditTextState[]) $VALUES.clone();
        }

        static {
            EditTextState editTextState = new EditTextState("INPUT", 0);
            INPUT = editTextState;
            EditTextState editTextState2 = new EditTextState("DISPLAY", 1);
            DISPLAY = editTextState2;
            EditTextState editTextState3 = new EditTextState("GONE", 2);
            GONE = editTextState3;
            EditTextState[] editTextStateArr = {editTextState, editTextState2, editTextState3};
            $VALUES = editTextStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(editTextStateArr);
        }

        public static EditTextState valueOf(String str) {
            return (EditTextState) Enum.valueOf(EditTextState.class, str);
        }

        public EditTextState(String str, int i) {
        }
    }

    /* loaded from: classes24.dex */
    public final class Template {
        public AbstractC737950SqM LIZ;
        public TextTemplateEffectHelper LIZIZ;
        public InterfaceC1360550lOs LIZJ;
        public ViewGroup LIZLLL;
        public View LJ;
        public int LJFF;
        public TextStickerEditText LJII;
        public String LJIIIIZZ;
        public C703340Rbd LJIIIZ;
        public View LJIIJ;
        public View LJIIJJI;
        public C1355040lFz LJIIL;
        public RectF LJIILJJIL;
        public CategoryTabLayout LJIILL;
        public AVRtlViewPager LJIILLIIL;
        public final Lazy LJIIZILJ;
        public boolean LJIJ;
        public PanelInfoModel LJIJI;
        public Function0<Unit> LJIJJLI;
        public FrameLayout LJIL;
        public View LJJ;
        public final Map<Integer, String> LJI = new ArrayMap();
        public String LJIILIIL = "";
        public final List<Function0<Unit>> LJIJJ = new ArrayList();

        public final TextTemplateCategoryDetailViewPagerAdapter LIZLLL() {
            return (TextTemplateCategoryDetailViewPagerAdapter) this.LJIIZILJ.getValue();
        }

        public final void LIZJ() throws Resources.NotFoundException {
            ViewGroup.LayoutParams layoutParams;
            int iLIZLLL;
            View mInputLayout = TextStickerInputLayoutV3.this.getMInputLayout();
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            if (mInputLayout != null) {
                layoutParams = mInputLayout.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            }
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin == 0 && (iLIZLLL = TextStickerInputLayoutV3.this.getKeva().LIZLLL()) > 0) {
                TextStickerInputLayoutV3.this.LJI(iLIZLLL);
                TextStickerInputLayoutV3.this.requestLayout();
                View mInputLayout2 = TextStickerInputLayoutV3.this.getMInputLayout();
                if (mInputLayout2 != null) {
                    final TextStickerInputLayoutV3 textStickerInputLayoutV3 = TextStickerInputLayoutV3.this;
                    TimonTransmit.android_view_View_post(mInputLayout2, new Runnable() { // from class: X.0lOr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1360550lOs interfaceC1360550lOs = this.LIZJ;
                            if (interfaceC1360550lOs != null) {
                                interfaceC1360550lOs.LIZJ(textStickerInputLayoutV3.getEditInputScreenCenterPoint());
                            }
                        }
                    });
                }
            }
            AVRtlViewPager aVRtlViewPager = (AVRtlViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(TextStickerInputLayoutV3.this.getRootView(), R.id._419_res_0x7f0ac918);
            this.LJIILLIIL = aVRtlViewPager;
            if (aVRtlViewPager != null) {
                aVRtlViewPager.setOffscreenPageLimit(3);
                aVRtlViewPager.setAdapter(LIZLLL());
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(TextStickerInputLayoutV3.this.getRootView(), R.id.npd);
            this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS30S0200000_17(TextStickerInputLayoutV3.this, this, 10));
            }
            this.LJIILL = (CategoryTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(TextStickerInputLayoutV3.this.getRootView(), R.id.zvv);
            CategoryTabLayout categoryTabLayout = this.LJIILL;
            if (categoryTabLayout != null) {
                categoryTabLayout.setDefaultAddTab(false);
                categoryTabLayout.setupWithViewPager(this.LJIILLIIL);
                categoryTabLayout.setTabSelectedListener(new InterfaceC744600T2p() { // from class: X.0lOp
                    public boolean LIZ;

                    @Override // X.InterfaceC744600T2p
                    public final void LIZIZ(C1374850llw c1374850llw) {
                    }

                    @Override // X.InterfaceC744600T2p
                    public final void LIZJ(C1374850llw c1374850llw) {
                    }

                    @Override // X.InterfaceC744600T2p
                    public final void LIZ(C1374850llw tab, boolean z) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        Object obj = tab.LIZ;
                        if (obj != null) {
                            TextStickerInputLayoutV3.Template template = this.LIZIZ;
                            if ((obj instanceof EffectCategoryModel) && this.LIZ) {
                                if (z) {
                                    EffectCategoryModel effectCategoryModel = (EffectCategoryModel) obj;
                                    template.LJI(effectCategoryModel);
                                    InterfaceC709600Rlj mTextStickerInputMobListener = TextStickerInputLayoutV3.this.getMTextStickerInputMobListener();
                                    if (mTextStickerInputMobListener != null) {
                                        mTextStickerInputMobListener.LIZJ(effectCategoryModel.getName(), "slide");
                                    }
                                } else {
                                    EffectCategoryModel effectCategoryModel2 = (EffectCategoryModel) obj;
                                    template.getClass();
                                    template.LJI(effectCategoryModel2);
                                    InterfaceC709600Rlj mTextStickerInputMobListener2 = TextStickerInputLayoutV3.this.getMTextStickerInputMobListener();
                                    if (mTextStickerInputMobListener2 != null) {
                                        mTextStickerInputMobListener2.LIZJ(effectCategoryModel2.getName(), "click");
                                    }
                                }
                            }
                            this.LIZ = true;
                        }
                    }
                });
            }
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, AFLambdaS387S0000000_29.get$arr$(201)), TuplesKt.to(CommonUiState.EMPTY, AFLambdaS353S0000000_1.get$arr$(425)), TuplesKt.to(CommonUiState.ERROR, new ALambdaS913S0100000_29(this, 567)));
            ViewGroup viewGroup = this.LIZLLL;
            if (viewGroup != null) {
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this.LJIIIZ = new C703340Rbd(context, mapMapOf, CommonUiState.NONE);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                C703340Rbd c703340Rbd = this.LJIIIZ;
                Intrinsics.checkNotNull(c703340Rbd);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, layoutParams2);
                viewGroup.addView(this.LJIIIZ);
            }
        }

        public Template() {
            this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(TextStickerInputLayoutV3.this, this, 66));
        }

        public final void LJ(Effect effect) {
            float f;
            LIZLLL().LJJ(effect, false);
            View view = this.LJIIJJI;
            if (view != null) {
                if (effect == null) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                view.setAlpha(f);
            }
            TextStickerInputLayoutV3 textStickerInputLayoutV3 = TextStickerInputLayoutV3.this;
            Template template = textStickerInputLayoutV3.x1;
            RectF rectF = null;
            if (template != null && template.LJIILJJIL != null) {
                if (template != null) {
                    rectF = template.LJIILJJIL;
                }
                textStickerInputLayoutV3.LJJIIZ(rectF);
            }
        }

        public final void LJFF(RectF rectF) {
            boolean z;
            FrameLayout frameLayout;
            int i;
            int i2 = 0;
            if (TextStickerInputLayoutV3.this.getCurEffect() != null && (!TextStickerInputLayoutV3.this.LJJII() || !EnableVideoTemplateProceedEditOfOneClickFilmFix3250.LIZ())) {
                z = true;
            } else {
                z = false;
            }
            FrameLayout frameLayout2 = this.LJIL;
            if (frameLayout2 != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                frameLayout2.setVisibility(i);
            }
            View view = this.LJIIJ;
            if (view != null) {
                if (!z) {
                    i2 = 4;
                }
                view.setVisibility(i2);
            }
            if (rectF != null && (frameLayout = this.LJIL) != null) {
                float y = frameLayout.getY();
                View view2 = this.LJIIJ;
                if (view2 != null) {
                    view2.setY(y - UnitUtils.dp2px(24.0d));
                }
            }
        }

        public final void LJI(EffectCategoryModel category) {
            Object next;
            Intrinsics.checkNotNullParameter(category, "category");
            Iterator it = ((ArrayList) LIZLLL().g).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1360360lOZ) next).LIZ, category)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1360360lOZ c1360360lOZ = (C1360360lOZ) next;
            if (c1360360lOZ != null && c1360360lOZ.LIZIZ.isEmpty()) {
                C703340Rbd c703340Rbd = this.LJIIIZ;
                if (c703340Rbd != null) {
                    c703340Rbd.setState(CommonUiState.LOADING);
                }
                TextTemplateEffectHelper textTemplateEffectHelper = this.LIZIZ;
                if (textTemplateEffectHelper != null) {
                    TextTemplateEffectHelper.LJFF(textTemplateEffectHelper, c1360360lOZ.LIZ.getKey(), new ALambdaS913S0100000_29(this, 568), new ALambdaS502S0200000_29(this, c1360360lOZ, 88));
                }
            }
        }

        public final void LJII(Function0<Unit> function0) {
            C703340Rbd c703340Rbd;
            List<Effect> list;
            List<Effect> listEmptyList;
            PanelInfoModel panelInfoModel = this.LJIJI;
            if (panelInfoModel != null) {
                Intrinsics.checkNotNull(panelInfoModel);
                List<EffectCategoryModel> categoryList = panelInfoModel.getCategoryList();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categoryList, 10));
                Iterator<T> it = categoryList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C1360360lOZ((EffectCategoryModel) it.next(), new ArrayList()));
                }
                C1360360lOZ c1360360lOZ = (C1360360lOZ) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                if (c1360360lOZ != null && (list = c1360360lOZ.LIZIZ) != null) {
                    PanelInfoModel panelInfoModel2 = this.LJIJI;
                    Intrinsics.checkNotNull(panelInfoModel2);
                    CategoryEffectModel categoryEffectModel = panelInfoModel2.getCategoryEffectModel();
                    if (categoryEffectModel == null || (listEmptyList = categoryEffectModel.getEffects()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    list.addAll(listEmptyList);
                }
                TextTemplateCategoryDetailViewPagerAdapter textTemplateCategoryDetailViewPagerAdapterLIZLLL = LIZLLL();
                textTemplateCategoryDetailViewPagerAdapterLIZLLL.getClass();
                ((ArrayList) textTemplateCategoryDetailViewPagerAdapterLIZLLL.g).clear();
                ((ArrayList) textTemplateCategoryDetailViewPagerAdapterLIZLLL.g).addAll(arrayList);
                textTemplateCategoryDetailViewPagerAdapterLIZLLL.notifyDataSetChanged();
                CategoryTabLayout categoryTabLayout = this.LJIILL;
                if (categoryTabLayout != null) {
                    PanelInfoModel panelInfoModel3 = this.LJIJI;
                    Intrinsics.checkNotNull(panelInfoModel3);
                    categoryTabLayout.setData(panelInfoModel3.getCategoryList());
                }
                Iterator it2 = ((ArrayList) this.LJIJJ).iterator();
                while (it2.hasNext()) {
                    ((Function0) it2.next()).invoke();
                }
                ((ArrayList) this.LJIJJ).clear();
                if (this.LJIJJLI == null && (c703340Rbd = this.LJIIIZ) != null) {
                    c703340Rbd.setState(CommonUiState.NONE);
                }
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            if (!this.LJIJ) {
                C703340Rbd c703340Rbd2 = this.LJIIIZ;
                if (c703340Rbd2 != null) {
                    c703340Rbd2.setState(CommonUiState.LOADING);
                }
                TextTemplateEffectHelper textTemplateEffectHelper = this.LIZIZ;
                if (textTemplateEffectHelper != null) {
                    Intrinsics.checkNotNull(textTemplateEffectHelper);
                    textTemplateEffectHelper.LJII(new ALambdaS913S0100000_29(this, 569), new ALambdaS502S0200000_29(this, (Template) function0, (Function0<Unit>) 89));
                } else {
                    C703340Rbd c703340Rbd3 = this.LJIIIZ;
                    if (c703340Rbd3 == null) {
                        return;
                    }
                    c703340Rbd3.setState(CommonUiState.ERROR);
                }
            }
        }

        public final void LIZIZ(String resourceId) {
            Object obj;
            C1360360lOZ next;
            C1374850llw tabAt;
            Object next2;
            Pair pair;
            C1374850llw tabAt2;
            C733600SjL c733600SjL;
            C732290ShE c732290ShE;
            TextTemplateStickerModel textTemplateStickerModel;
            Intrinsics.checkNotNullParameter(resourceId, "resourceId");
            if (!this.LJIJ) {
                ((ArrayList) this.LJIJJ).add(new ALambdaS205S1100000_29(this, resourceId, 9));
                return;
            }
            Iterator<C1360360lOZ> it = LIZLLL().g.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.LIZ.getKey(), "text_picture_pixel")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1360360lOZ c1360360lOZ = next;
            if (c1360360lOZ == null) {
                return;
            }
            if (C676810QZw.LIZIZ(c1360360lOZ.LIZIZ)) {
                String tabId = c1360360lOZ.LIZ.getId();
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                if (TextUtils.isEmpty(tabId)) {
                    Iterator it2 = ((ArrayList) LIZLLL().g).iterator();
                    int i = 0;
                    while (it2.hasNext()) {
                        Object next3 = it2.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Iterator<T> it3 = ((C1360360lOZ) next3).LIZIZ.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                Object next4 = it3.next();
                                if (Intrinsics.areEqual(((Effect) next4).getResourceId(), resourceId)) {
                                    if (next4 != null) {
                                        pair = TuplesKt.to(Integer.valueOf(i), next4);
                                    }
                                }
                            }
                        }
                        i = i2;
                    }
                    return;
                }
                Iterator it4 = ((ArrayList) LIZLLL().g).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next2 = it4.next();
                        if (Intrinsics.areEqual(((C1360360lOZ) next2).LIZ.getId(), tabId)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                C1360360lOZ c1360360lOZ2 = (C1360360lOZ) next2;
                if (c1360360lOZ2 == null) {
                    return;
                }
                Integer numValueOf = Integer.valueOf(((ArrayList) LIZLLL().g).indexOf(c1360360lOZ2));
                Iterator<T> it5 = c1360360lOZ2.LIZIZ.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next5 = it5.next();
                    if (Intrinsics.areEqual(((Effect) next5).getResourceId(), resourceId)) {
                        obj = next5;
                        break;
                    }
                }
                pair = TuplesKt.to(numValueOf, obj);
                if (pair != null) {
                    TextStickerInputLayoutV3 textStickerInputLayoutV3 = TextStickerInputLayoutV3.this;
                    CategoryTabLayout categoryTabLayout = this.LJIILL;
                    if (categoryTabLayout != null && (tabAt2 = categoryTabLayout.getTabAt(((Number) pair.getFirst()).intValue())) != null) {
                        categoryTabLayout.selectTab(tabAt2);
                        if (pair.getSecond() != null) {
                            LIZLLL().LJJ((Effect) pair.getSecond(), true);
                            textStickerInputLayoutV3.setCurEffect((Effect) pair.getSecond());
                            AbstractC737950SqM abstractC737950SqM = this.LIZ;
                            if (abstractC737950SqM != null && (c733600SjL = abstractC737950SqM.LIZLLL) != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
                                textStickerInputLayoutV3.LJJIJIL(textTemplateStickerModel.getTemplateAlignModes().get(0), textTemplateStickerModel.getTemplateTextColors().get(0), textTemplateStickerModel.getTemplateTextModes().get(0), textTemplateStickerModel.getTemplateFontTypes().get(0));
                            }
                            textStickerInputLayoutV3.LJJIL(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            CategoryTabLayout categoryTabLayout2 = this.LJIILL;
            if (categoryTabLayout2 != null && (tabAt = categoryTabLayout2.getTabAt(((ArrayList) LIZLLL().g).indexOf(c1360360lOZ))) != null) {
                categoryTabLayout2.selectTab(tabAt);
            }
            this.LJIJJLI = new ALambdaS205S1100000_29(this, resourceId, 10);
            TextStickerInputLayoutV3.this.setEditTextState(EditTextState.GONE);
        }

        public final void LIZ(String effectId, String tabId) {
            Object obj;
            C1360360lOZ next;
            List<Effect> list;
            CategoryTabLayout categoryTabLayout;
            C1374850llw tabAt;
            Object next2;
            Pair pair;
            C1374850llw tabAt2;
            C733600SjL c733600SjL;
            C732290ShE c732290ShE;
            TextTemplateStickerModel textTemplateStickerModel;
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            if (!this.LJIJ) {
                ((ArrayList) this.LJIJJ).add(new ALambdaS74S2100000_29(this, effectId, tabId, 1));
                return;
            }
            Iterator<C1360360lOZ> it = LIZLLL().g.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.LIZ.getId(), tabId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1360360lOZ c1360360lOZ = next;
            if (c1360360lOZ != null) {
                list = c1360360lOZ.LIZIZ;
            } else {
                list = null;
            }
            if (C676810QZw.LIZIZ(list)) {
                if (TextUtils.isEmpty(tabId)) {
                    Iterator it2 = ((ArrayList) LIZLLL().g).iterator();
                    int i = 0;
                    while (it2.hasNext()) {
                        Object next3 = it2.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Iterator<T> it3 = ((C1360360lOZ) next3).LIZIZ.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                Object next4 = it3.next();
                                if (Intrinsics.areEqual(((Effect) next4).getEffectId(), effectId)) {
                                    if (next4 != null) {
                                        pair = TuplesKt.to(Integer.valueOf(i), next4);
                                    }
                                }
                            }
                        }
                        i = i2;
                    }
                    return;
                }
                Iterator it4 = ((ArrayList) LIZLLL().g).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next2 = it4.next();
                        if (Intrinsics.areEqual(((C1360360lOZ) next2).LIZ.getId(), tabId)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                C1360360lOZ c1360360lOZ2 = (C1360360lOZ) next2;
                if (c1360360lOZ2 == null) {
                    return;
                }
                Integer numValueOf = Integer.valueOf(((ArrayList) LIZLLL().g).indexOf(c1360360lOZ2));
                Iterator<T> it5 = c1360360lOZ2.LIZIZ.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next5 = it5.next();
                    if (Intrinsics.areEqual(((Effect) next5).getEffectId(), effectId)) {
                        obj = next5;
                        break;
                    }
                }
                pair = TuplesKt.to(numValueOf, obj);
                if (pair != null) {
                    TextStickerInputLayoutV3 textStickerInputLayoutV3 = TextStickerInputLayoutV3.this;
                    CategoryTabLayout categoryTabLayout2 = this.LJIILL;
                    if (categoryTabLayout2 != null && (tabAt2 = categoryTabLayout2.getTabAt(((Number) pair.getFirst()).intValue())) != null) {
                        categoryTabLayout2.selectTab(tabAt2);
                        LIZLLL().LJJ((Effect) pair.getSecond(), true);
                        textStickerInputLayoutV3.setCurEffect((Effect) pair.getSecond());
                        AbstractC737950SqM abstractC737950SqM = this.LIZ;
                        if (abstractC737950SqM != null && (c733600SjL = abstractC737950SqM.LIZLLL) != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
                            textStickerInputLayoutV3.LJJIJIL(textTemplateStickerModel.getTemplateAlignModes().get(0), textTemplateStickerModel.getTemplateTextColors().get(0), textTemplateStickerModel.getTemplateTextModes().get(0), textTemplateStickerModel.getTemplateFontTypes().get(0));
                        }
                        textStickerInputLayoutV3.LJJIL(false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (c1360360lOZ != null && (categoryTabLayout = this.LJIILL) != null && (tabAt = categoryTabLayout.getTabAt(((ArrayList) LIZLLL().g).indexOf(c1360360lOZ))) != null) {
                categoryTabLayout.selectTab(tabAt);
            }
            this.LJIJJLI = new ALambdaS74S2100000_29(this, effectId, tabId, 2);
            TextStickerInputLayoutV3.this.setEditTextState(EditTextState.GONE);
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3, com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LIZ() {
        InterfaceC1360550lOs interfaceC1360550lOs;
        super.LIZ();
        Template template = this.x1;
        if (template != null && (interfaceC1360550lOs = template.LIZJ) != null) {
            interfaceC1360550lOs.LIZLLL(false);
        }
    }

    public final boolean LJJI() {
        C1361440lQJ c1361440lQJ = this.H1;
        if (c1361440lQJ == null || !c1361440lQJ.LIZJ) {
            return false;
        }
        return true;
    }

    public final int getOriginLayer() {
        C1361440lQJ c1361440lQJ = this.H1;
        if (c1361440lQJ != null) {
            return c1361440lQJ.LIZLLL;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public List<TextExtraStruct> getTextExtraList() {
        TextStickerEditText mEditText = getMEditText();
        Intrinsics.checkNotNull(mEditText, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText");
        return ((HashTagMentionEditText) mEditText).getTextExtraStructListWithHashTag();
    }

    /* loaded from: classes24.dex */
    public final class AlignGroup extends C1360650lP2 {
        public ViewGroup LJFF;
        public final Drawable LJI;
        public final Integer[] LJII;

        @Override // X.C1360650lP2
        public final void LIZIZ() {
            TextStickerEditText mEditText;
            LJ();
            if (TextStickerInputLayoutV3.this.getCurEffect() == null && (mEditText = TextStickerInputLayoutV3.this.getMEditText()) != null) {
                mEditText.setAligin(this.LIZIZ);
            }
        }

        @Override // X.C1360650lP2
        public final void LJ() {
            ViewGroup viewGroup = this.LJFF;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alignGroup");
                viewGroup = null;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (this.LIZIZ == this.LJII[i].intValue()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(this.LJI);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(null);
                }
            }
        }

        public AlignGroup() {
            super(TextStickerInputLayoutV3.this);
            this.LJI = TextStickerInputLayoutV3.this.getContext().getDrawable(R.drawable.__res_0x7f0805a8);
            this.LJII = new Integer[]{1, 2, 3};
        }

        @Override // X.C1360650lP2
        public final void LIZ(View view) {
            if (view == null) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ajn);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.LJFF = viewGroup;
            ViewGroup viewGroup2 = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alignGroup");
                viewGroup = null;
            }
            TextStickerInputLayoutV3 textStickerInputLayoutV3 = TextStickerInputLayoutV3.this;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                C1373670lk2.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i), 300, new ALambdaS119S0201000_29(textStickerInputLayoutV3, this, i, 3));
            }
            ViewGroup viewGroup3 = this.LJFF;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alignGroup");
                viewGroup3 = null;
            }
            float f = 40;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ViewGroup viewGroup4 = this.LJFF;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alignGroup");
            } else {
                viewGroup2 = viewGroup4;
            }
            View[] viewArr = (View[]) SequencesKt___SequencesKt.toList(ViewGroupKt.getChildren(viewGroup2)).toArray(new View[0]);
            ViewExtensionsKt.increaseHitAreaForViews(viewGroup3, iRoundToInt, iRoundToInt2, (View[]) Arrays.copyOf(viewArr, viewArr.length));
            LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LJIIIIZZ() {
        C737940SqL c737940SqL = this.p1;
        if (c737940SqL != null) {
            CreativeMonitorExperiment.LJII("tool_performance_text_editor_enter", new ALambdaS31S0200100_17(SystemClock.elapsedRealtime(), c737940SqL, this, 1));
        }
        this.p1 = null;
    }

    public final boolean LJJIFFI() {
        String str;
        if (!LJJI()) {
            return false;
        }
        C1361440lQJ c1361440lQJ = this.H1;
        if (c1361440lQJ != null && (str = c1361440lQJ.LIZIZ) != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public int getTemplateUsed() {
        AbstractC737950SqM abstractC737950SqM;
        if (this.v1 == null) {
            return 0;
        }
        Template template = this.x1;
        if (template != null && (abstractC737950SqM = template.LIZ) != null && Intrinsics.areEqual(abstractC737950SqM.LJFF(), Boolean.TRUE)) {
            return 2;
        }
        return 1;
    }

    public final class MentionHash {
        public ImageView LIZ;
        public ImageView LIZIZ;
        public C1636250sZY LIZJ;
        public HashTagModule LIZLLL;
        public ConstraintLayout LJ;
        public AtFriendViewDelegate LJFF;
        public View LJI;
        public HashTagStickerListView LJII;
        public boolean LJIIIIZZ;
        public boolean LJIIIZ;

        public final void LIZJ() throws JSONException {
            if (TextStickerInputLayoutV3.this.getEditModel() != null) {
                VideoPublishEditModel editModel = TextStickerInputLayoutV3.this.getEditModel();
                Intrinsics.checkNotNull(editModel);
                C738400Sr5 c738400Sr5LJ = C738390Sr4.LJ(editModel);
                HashTagStickerListView hashTagStickerListView = this.LJII;
                if (hashTagStickerListView != null) {
                    hashTagStickerListView.d = new ALambdaS849S0100000_18(c738400Sr5LJ, 336);
                }
            }
            IEditDataDelegate editData = TextStickerInputLayoutV3.this.getEditData();
            if (editData != null) {
                C738400Sr5 c738400Sr5LIZIZ = C738390Sr4.LIZIZ(editData);
                HashTagStickerListView hashTagStickerListView2 = this.LJII;
                if (hashTagStickerListView2 != null) {
                    hashTagStickerListView2.d = new ALambdaS849S0100000_18(c738400Sr5LIZIZ, 337);
                }
            }
        }

        public final void LIZ() {
            String contentType;
            InterfaceC737870SqE shortVideoContext;
            EditContextModel editContextModel;
            InterfaceC738130Sqe mobData;
            String creationId;
            EditContextModel editContextModel2;
            if (this.LJFF == null) {
                String creationId2 = null;
                if (TextStickerInputLayoutV3.this.getEditModel() != null) {
                    String strLJIL = VideoPublishEditModelExtKt.LJIL(TextStickerInputLayoutV3.this.getEditModel());
                    VideoPublishEditModel editModel = TextStickerInputLayoutV3.this.getEditModel();
                    if (editModel != null && (editContextModel2 = editModel.getEditContextModel()) != null) {
                        creationId = editContextModel2.getCreationId();
                    } else {
                        creationId = null;
                    }
                    LIZIZ(strLJIL, creationId);
                }
                if (TextStickerInputLayoutV3.this.getEditData() != null) {
                    IEditDataDelegate editData = TextStickerInputLayoutV3.this.getEditData();
                    if (editData != null && (mobData = editData.getMobData()) != null) {
                        contentType = mobData.getContentType();
                    } else {
                        contentType = null;
                    }
                    IEditDataDelegate editData2 = TextStickerInputLayoutV3.this.getEditData();
                    if (editData2 != null && (shortVideoContext = editData2.getShortVideoContext()) != null && (editContextModel = shortVideoContext.getEditContextModel()) != null) {
                        creationId2 = editContextModel.getCreationId();
                    }
                    LIZIZ(contentType, creationId2);
                }
            }
        }

        public MentionHash() {
        }

        public final void LIZIZ(String str, String str2) {
            Context context = TextStickerInputLayoutV3.this.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TrackExtKt$asTrackingContext$4 trackExtKt$asTrackingContext$4LJ = null;
            AtFriendViewDelegate atFriendViewDelegate = new AtFriendViewDelegate(context, null, 0, true);
            this.LJFF = atFriendViewDelegate;
            Intrinsics.checkNotNull(atFriendViewDelegate);
            final TextStickerInputLayoutV3 textStickerInputLayoutV3 = TextStickerInputLayoutV3.this;
            atFriendViewDelegate.setId(ViewCompat.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(atFriendViewDelegate, "com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3$MentionHash.initMentionSearchListView()");
            atFriendViewDelegate.setAtFriendViewCallback(new InterfaceC1385060m2P() { // from class: X.1AAd
                @Override // X.InterfaceC1385060m2P
                public final void LJJJJ(User user) {
                    C1636250sZY c1636250sZY = this.a.LIZJ;
                    if (c1636250sZY != null) {
                        c1636250sZY.LIZIZ(user);
                    }
                    AtFriendViewDelegate atFriendViewDelegate2 = this.a.LJFF;
                    if (atFriendViewDelegate2 != null) {
                        atFriendViewDelegate2.setSelectedUser(null);
                    }
                    textStickerInputLayoutV3.H0 = false;
                }
            });
            atFriendViewDelegate.setOnMentionShowListener(new InterfaceC1385080m2R() { // from class: X.1AAb
                @Override // X.InterfaceC1385080m2R
                public final boolean LJFF() {
                    if (textStickerInputLayoutV3.getTabState() != BaseTextStickerInputLayoutV3.TabState.MENTION_SUG) {
                        return true;
                    }
                    return false;
                }
            });
            IEditDataDelegate editData = textStickerInputLayoutV3.getEditData();
            if (editData != null) {
                trackExtKt$asTrackingContext$4LJ = C0T61.LJ(editData);
            }
            atFriendViewDelegate.LIZ(str, str2, trackExtKt$asTrackingContext$4LJ);
            ConstraintLayout constraintLayout = this.LJ;
            if (constraintLayout != null) {
                constraintLayout.addView(this.LJFF, new FrameLayout.LayoutParams(-1, -2, 80));
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                AtFriendViewDelegate atFriendViewDelegate2 = this.LJFF;
                Intrinsics.checkNotNull(atFriendViewDelegate2);
                constraintSet.connect(atFriendViewDelegate2.getId(), 3, R.id._2or_res_0x7f0aba5f, 4);
                AtFriendViewDelegate atFriendViewDelegate3 = this.LJFF;
                Intrinsics.checkNotNull(atFriendViewDelegate3);
                constraintSet.connect(atFriendViewDelegate3.getId(), 4, constraintLayout.getId(), 4);
                constraintSet.applyTo(constraintLayout);
            }
        }
    }

    /* loaded from: classes24.dex */
    public final class ShadeGroup extends C744830T3m {
        public ViewGroup LJ;
        public final Drawable LJFF;
        public final TextStickerEditText.FillMode[] LJI;

        @Override // X.C744830T3m
        public final void LIZIZ() {
            TextStickerEditText mEditText;
            LJFF();
            if (TextStickerInputLayoutV3.this.getCurEffect() == null && (mEditText = TextStickerInputLayoutV3.this.getMEditText()) != null) {
                mEditText.LIZJ(TextStickerInputLayoutV3.this.getMColor().LIZ, this.LIZ);
            }
        }

        @Override // X.C744830T3m
        public final void LJFF() {
            ViewGroup viewGroup = this.LJ;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shadeGroup");
                viewGroup = null;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (this.LIZ == this.LJI[i]) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(this.LJFF);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(null);
                }
            }
        }

        @Override // X.C744830T3m
        public final void LIZLLL(TextStickerEditText.FillMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.LIZ = mode;
            LIZIZ();
        }

        public ShadeGroup() {
            super(TextStickerInputLayoutV3.this);
            this.LJFF = TextStickerInputLayoutV3.this.getContext().getDrawable(R.drawable.__res_0x7f0805a8);
            this.LJI = new TextStickerEditText.FillMode[]{TextStickerEditText.FillMode.MODE_TEXT_COLOR, TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR, TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR};
        }

        @Override // X.C744830T3m
        public final void LJ(C1371380lgL c1371380lgL) {
            if (c1371380lgL == null) {
                return;
            }
            ViewGroup viewGroup = null;
            if (!c1371380lgL.LIZ()) {
                ViewGroup viewGroup2 = this.LJ;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shadeGroup");
                    viewGroup2 = null;
                }
                viewGroup2.setAlpha(0.34f);
                ViewGroup viewGroup3 = this.LJ;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shadeGroup");
                    viewGroup3 = null;
                }
                int childCount = viewGroup3.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup3, i).setEnabled(false);
                }
                ViewGroup viewGroup4 = this.LJ;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shadeGroup");
                } else {
                    viewGroup = viewGroup4;
                }
                viewGroup.setTag(Boolean.FALSE);
                return;
            }
            ViewGroup viewGroup5 = this.LJ;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shadeGroup");
                viewGroup5 = null;
            }
            viewGroup5.setAlpha(1.0f);
            ViewGroup viewGroup6 = this.LJ;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shadeGroup");
                viewGroup6 = null;
            }
            int childCount2 = viewGroup6.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup6, i2).setEnabled(true);
            }
            ViewGroup viewGroup7 = this.LJ;
            if (viewGroup7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shadeGroup");
            } else {
                viewGroup = viewGroup7;
            }
            viewGroup.setTag(Boolean.TRUE);
        }

        @Override // X.C744830T3m
        public final void LIZ(View view) {
            if (view == null) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xz2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.LJ = viewGroup;
            ViewGroup viewGroup2 = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shadeGroup");
                viewGroup = null;
            }
            TextStickerInputLayoutV3 textStickerInputLayoutV3 = TextStickerInputLayoutV3.this;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                C1373670lk2.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i), 300, new ALambdaS119S0201000_29(textStickerInputLayoutV3, this, i, 4));
            }
            ViewGroup viewGroup3 = this.LJ;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shadeGroup");
                viewGroup3 = null;
            }
            float f = 40;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ViewGroup viewGroup4 = this.LJ;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shadeGroup");
            } else {
                viewGroup2 = viewGroup4;
            }
            View[] viewArr = (View[]) SequencesKt___SequencesKt.toList(ViewGroupKt.getChildren(viewGroup2)).toArray(new View[0]);
            ViewExtensionsKt.increaseHitAreaForViews(viewGroup3, iRoundToInt, iRoundToInt2, (View[]) Arrays.copyOf(viewArr, viewArr.length));
            LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final boolean LJFF() {
        boolean z = false;
        if (LJJI()) {
            return false;
        }
        int i = C1AAT.LIZ[getTabState().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && (i == 4 || i == 7)) {
                }
            } else {
                LJJIZ(BaseTextStickerInputLayoutV3.TabState.TEMPLATE, false, false);
            }
            z = true;
        } else {
            z = true;
        }
        LJJIII("user_hide_keyboard");
        return z;
    }

    public final void LJIL() {
        List<TextStickerTextWrap> listEmptyList;
        LIZLLL(true);
        LIZ();
        this.f = C0SZM.LIZ(new C744620T2r(this), this);
        Function4<List<TextStickerTextWrap>, C737990SqQ, C1361440lQJ, Boolean, Unit> resultUnit = getResultUnit();
        if (resultUnit != null) {
            C738000SqR c738000SqR = this.y1;
            if (c738000SqR == null || (listEmptyList = c738000SqR.LIZ) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C737990SqQ c737990SqQ = this.C1;
            if (c737990SqQ == null) {
                c737990SqQ = new C737990SqQ((Integer) null, (Integer) null, (Integer) null, (String) null, (Integer) null, 63);
            }
            resultUnit.invoke(listEmptyList, c737990SqQ, this.H1, null);
        }
        super.LJIIJ();
        LJJ();
    }

    public final void LJJIIJ() {
        BaseTextStickerInputLayoutV3.TabState tabState = getTabState();
        BaseTextStickerInputLayoutV3.TabState tabState2 = BaseTextStickerInputLayoutV3.TabState.STYLE;
        if (tabState != tabState2 && getTabState() != BaseTextStickerInputLayoutV3.TabState.NULL) {
            if (this.v1 == null) {
                LJJIZ(tabState2, false, false);
            }
            if (!this.d) {
                LIZ();
                C620802Nn.LIZ(new ALambdaS860S0100000_29(this, 742));
            }
        }
    }

    public final void LJJIIJZLJL() {
        InterfaceC1386040m3z interfaceC1386040m3z;
        InterfaceC1386040m3z interfaceC1386040m3z2 = this.S;
        if (interfaceC1386040m3z2 != null && interfaceC1386040m3z2.isShowing() && (interfaceC1386040m3z = this.S) != null) {
            interfaceC1386040m3z.dismiss();
        }
        invalidate();
        this.P.LIZLLL = -1;
        View view = this.W;
        if (view != null) {
            view.setRotationX(0.0f);
        }
        View view2 = this.W;
        if (view2 != null) {
            view2.setTranslationX(0.0f);
        }
        View view3 = this.W;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
        }
    }

    private final int getAtCount() {
        int i = 0;
        if (getMEditText() instanceof HashTagMentionEditText) {
            TextStickerEditText mEditText = getMEditText();
            Intrinsics.checkNotNull(mEditText, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText");
            List<TextExtraStruct> textExtraStructListWithHashTag = ((HashTagMentionEditText) mEditText).getTextExtraStructListWithHashTag();
            if (textExtraStructListWithHashTag != null && (!(textExtraStructListWithHashTag instanceof Collection) || !textExtraStructListWithHashTag.isEmpty())) {
                Iterator<T> it = textExtraStructListWithHashTag.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((TextExtraStruct) it.next()).getType() == 0 && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i;
    }

    private final int getHashTagCount() {
        int i = 0;
        if (getMEditText() instanceof HashTagMentionEditText) {
            TextStickerEditText mEditText = getMEditText();
            Intrinsics.checkNotNull(mEditText, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText");
            List<TextExtraStruct> textExtraStructListWithHashTag = ((HashTagMentionEditText) mEditText).getTextExtraStructListWithHashTag();
            if (textExtraStructListWithHashTag != null && (!(textExtraStructListWithHashTag instanceof Collection) || !textExtraStructListWithHashTag.isEmpty())) {
                Iterator<T> it = textExtraStructListWithHashTag.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((TextExtraStruct) it.next()).getType() == 1 && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i;
    }

    public final void LJJ() {
        ImageView imageView;
        AtFriendViewDelegate atFriendViewDelegate;
        AtFriendViewDelegate atFriendViewDelegate2;
        AtFriendViewDelegate atFriendViewDelegate3;
        MentionHash mentionHash = this.T1;
        if (mentionHash != null && (atFriendViewDelegate3 = mentionHash.LJFF) != null) {
            atFriendViewDelegate3.LIZJ();
        }
        MentionHash mentionHash2 = this.T1;
        if (mentionHash2 != null && (atFriendViewDelegate2 = mentionHash2.LJFF) != null) {
            atFriendViewDelegate2.LIZIZ();
        }
        MentionHash mentionHash3 = this.T1;
        if (mentionHash3 != null && (atFriendViewDelegate = mentionHash3.LJFF) != null) {
            atFriendViewDelegate.setSelectedUser(null);
        }
        C677900Qbh c677900Qbh = this.L1;
        if (c677900Qbh != null && (imageView = c677900Qbh.LIZLLL) != null) {
            imageView.performClick();
        }
        setCurEffect(null);
        TextSizeSlider textSizeSlider = this.b1;
        if (textSizeSlider != null) {
            textSizeSlider.LIZIZ();
        }
        List<RectF> list = this.P.LIZIZ;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        C0X73 c0x73 = this.P;
        c0x73.LIZJ = 0;
        c0x73.LIZLLL = -1;
        LJJIIJZLJL();
        TextStickerEditText mEditText = getMEditText();
        if (mEditText != null) {
            mEditText.setText((CharSequence) null);
        }
        LJJIL(false);
    }

    public final boolean LJJII() {
        Object obj;
        AbstractC737950SqM abstractC737950SqM;
        C733600SjL c733600SjL;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        InterfaceC734040Sk3 interfaceC734040Sk3;
        Function0<Boolean> function0LIZIZ;
        Template template = this.x1;
        C734020Sk1 c734020Sk1 = null;
        if (template != null) {
            obj = template.LIZ;
        } else {
            obj = null;
        }
        if (obj instanceof C734020Sk1) {
            c734020Sk1 = (C734020Sk1) obj;
        }
        if (template != null && (abstractC737950SqM = template.LIZ) != null && (c733600SjL = abstractC737950SqM.LIZLLL) != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null && textTemplateStickerModel.getInPixelTemplate() && c734020Sk1 != null && (interfaceC734040Sk3 = c734020Sk1.LJI) != null && (function0LIZIZ = interfaceC734040Sk3.LIZIZ()) != null && function0LIZIZ.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    public final void LJJIJIIJIL() {
        if (getMEditText() == null) {
            return;
        }
        BaseTextStickerInputLayoutV3.Font mFont = getMFont();
        TextStickerEditText mEditText = getMEditText();
        Intrinsics.checkNotNull(mEditText);
        String fontType = mEditText.getFontType();
        if (fontType == null) {
            fontType = "default";
        }
        mFont.LJFF(fontType);
        C1371290lgC c1371290lgC = getMFont().LIZ;
        if (c1371290lgC != null) {
            c1371290lgC.LJFF();
        }
        C744830T3m mShade = getMShade();
        TextStickerEditText mEditText2 = getMEditText();
        Intrinsics.checkNotNull(mEditText2);
        TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.getFillMode(mEditText2.getBgColorMode());
        Intrinsics.checkNotNullExpressionValue(fillMode, "getFillMode(...)");
        mShade.getClass();
        mShade.LIZ = fillMode;
        C1361390lQE mColor = getMColor();
        TextStickerEditText mEditText3 = getMEditText();
        Intrinsics.checkNotNull(mEditText3);
        mColor.LIZ = mEditText3.getBgColor();
        mColor.LIZIZ();
        getMShade().LIZLLL(getMShade().LIZ);
        C1360650lP2 mAlign = getMAlign();
        TextStickerEditText mEditText4 = getMEditText();
        Intrinsics.checkNotNull(mEditText4);
        mAlign.LIZLLL(mEditText4.getAlign());
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public Point getEditInputScreenCenterPoint() {
        AbstractC737950SqM abstractC737950SqM;
        int iLJIIIZ;
        C734020Sk1 c734020Sk1;
        InterfaceC734040Sk3 interfaceC734040Sk3;
        Function0<Boolean> function0LIZJ;
        int[] iArr = new int[2];
        View mInputLayout = getMInputLayout();
        Intrinsics.checkNotNull(mInputLayout);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(mInputLayout, iArr);
        View mInputLayout2 = getMInputLayout();
        Intrinsics.checkNotNull(mInputLayout2);
        int width = mInputLayout2.getWidth() / 2;
        View mInputLayout3 = getMInputLayout();
        Intrinsics.checkNotNull(mInputLayout3);
        Point point = new Point(width, mInputLayout3.getHeight() / 2);
        Template template = this.x1;
        Boolean boolInvoke = null;
        if (template != null) {
            abstractC737950SqM = template.LIZ;
        } else {
            abstractC737950SqM = null;
        }
        if ((abstractC737950SqM instanceof C734020Sk1) && (c734020Sk1 = (C734020Sk1) abstractC737950SqM) != null && (interfaceC734040Sk3 = c734020Sk1.LJI) != null && (function0LIZJ = interfaceC734040Sk3.LIZJ()) != null) {
            boolInvoke = function0LIZJ.invoke();
        }
        if (C759160TjT.LIZLLL(boolInvoke)) {
            iLJIIIZ = 0;
        } else {
            iLJIIIZ = C736350Snm.LJIIIZ(C736350Snm.LIZ);
        }
        int i = (iArr[0] + point.x) - iLJIIIZ;
        View mInputLayout4 = getMInputLayout();
        Intrinsics.checkNotNull(mInputLayout4);
        return new Point(i, ((int) mInputLayout4.getY()) + point.y);
    }

    public final C737990SqQ getLastNativeSetData() {
        int iLIZJ = getKeva().LIZJ();
        int iLIZIZ = getKeva().LIZIZ();
        int i = getKeva().LIZ.getInt("last_selected_font_color_edit", -1);
        String string = getKeva().LIZ.getString("last_selected_font_type_edit", "default");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!(!Intrinsics.areEqual(string, "default"))) {
            string = null;
        }
        return new C737990SqQ(Integer.valueOf(iLIZJ), Integer.valueOf(i), Integer.valueOf(iLIZIZ), string, (Integer) null, 48);
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3, com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LJIIJJI() {
        TextView textView;
        C1371290lgC c1371290lgC;
        if (this.v1 == null && (c1371290lgC = getMFont().LIZ) != null) {
            c1371290lgC.LJFF();
        }
        C0X72 mShowV2Listener = getMShowV2Listener();
        if (mShowV2Listener != null) {
            mShowV2Listener.onShow();
        }
        C0X6F c0x6f = this.V1;
        if (c0x6f != null && (textView = c0x6f.LIZIZ) != null && c0x6f.LIZJ != null && c0x6f.LIZLLL != null) {
            Intrinsics.checkNotNull(textView);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            int i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            TextView textView2 = c0x6f.LIZIZ;
            Intrinsics.checkNotNull(textView2);
            int width = textView2.getWidth();
            TextView textView3 = c0x6f.LIZJ;
            Intrinsics.checkNotNull(textView3);
            ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            int i2 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
            TextView textView4 = c0x6f.LIZJ;
            Intrinsics.checkNotNull(textView4);
            int width2 = textView4.getWidth();
            View view = c0x6f.LIZLLL;
            Intrinsics.checkNotNull(view);
            int width3 = view.getWidth();
            c0x6f.LJ = i + ((width - width3) / 2.0f);
            c0x6f.LJFF = i2 + ((width2 - width3) / 2.0f);
            int i3 = C1AAU.LIZ[c0x6f.LJII.getTabState().ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    View view2 = c0x6f.LIZLLL;
                    Intrinsics.checkNotNull(view2);
                    view2.setX(c0x6f.LJFF);
                } else {
                    View view3 = c0x6f.LIZLLL;
                    Intrinsics.checkNotNull(view3);
                    view3.setX(c0x6f.LJ);
                }
            } else {
                View view4 = c0x6f.LIZLLL;
                Intrinsics.checkNotNull(view4);
                view4.setX(c0x6f.LJFF);
            }
        }
        TextSizeSlider textSizeSlider = this.b1;
        if (textSizeSlider != null) {
            TextSizeSlider.LJFF(textSizeSlider, getMEditText(), 6);
            if (ArraysKt___ArraysKt.contains(new BaseTextStickerInputLayoutV3.TabState[]{BaseTextStickerInputLayoutV3.TabState.STYLE, BaseTextStickerInputLayoutV3.TabState.MENTION_SUG, BaseTextStickerInputLayoutV3.TabState.HASH_SUG}, getTabState())) {
                textSizeSlider.LIZJ(100L);
            }
        }
    }

    public final void LJJIJIIJI() throws Resources.NotFoundException {
        TextStickerEditText textStickerEditText;
        TextStickerEditText textStickerEditText2 = this.s;
        if (textStickerEditText2 != null) {
            textStickerEditText2.setFontType(C0T36.LJIIIIZZ().LIZLLL(getScene()));
        }
        int scene = getScene();
        if (scene == 0 || scene == 3) {
            int iLJII = C0T36.LJII(C0T36.LJIIIIZZ().LIZIZ);
            if (iLJII > 0) {
                TextStickerEditText textStickerEditText3 = this.s;
                if (textStickerEditText3 != null) {
                    textStickerEditText3.setFontSize(iLJII);
                }
            } else {
                TextStickerEditText textStickerEditText4 = this.s;
                if (textStickerEditText4 != null) {
                    textStickerEditText4.setFontSize(this.j);
                }
            }
        }
        this.k.LIZLLL(TextStickerEditText.FillMode.MODE_TEXT_COLOR);
        this.l.LIZLLL(2);
        TextStickerEditText textStickerEditText5 = this.s;
        if (textStickerEditText5 != null) {
            textStickerEditText5.LJ(0, "");
        }
        Template template = this.x1;
        if (template != null && (textStickerEditText = template.LJII) != null) {
            textStickerEditText.LJ(0, "");
        }
        C744830T3m mShade = getMShade();
        TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.getFillMode(getKeva().LIZJ());
        Intrinsics.checkNotNullExpressionValue(fillMode, "getFillMode(...)");
        mShade.LIZLLL(fillMode);
        getMAlign().LIZLLL(getKeva().LIZIZ());
        if (this.f9673J) {
            String string = getKeva().LIZ.getString("last_selected_font_type_edit", "default");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (!Intrinsics.areEqual(string, "default")) {
                getMFont().LJFF(string);
            }
            C1361390lQE mColor = getMColor();
            mColor.LIZ = getKeva().LIZ.getInt("last_selected_font_color_edit", -1);
            mColor.LIZIZ();
        }
    }

    public final void getTextCorrectConfig() {
        List<ErrorTextDataRes> matches;
        Integer numValueOf;
        int top;
        int offset;
        int length;
        ErrorTextDataRes errorTextDataRes;
        ErrorTextDataRes errorTextDataRes2;
        List<RectF> list = this.P.LIZIZ;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        C0X73 c0x73 = this.P;
        c0x73.LIZJ = 0;
        c0x73.LIZLLL = -1;
        TextCorrectResult textCorrectResult = this.Q;
        if (textCorrectResult != null && (matches = textCorrectResult.getMatches()) != null && (!matches.isEmpty()) && getMEditText() != null) {
            C0X73 c0x732 = this.P;
            TextCorrectResult textCorrectResult2 = this.Q;
            Intrinsics.checkNotNull(textCorrectResult2);
            List<ErrorTextDataRes> matches2 = textCorrectResult2.getMatches();
            if (matches2 != null) {
                numValueOf = Integer.valueOf(matches2.size());
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNull(numValueOf);
            c0x732.LIZJ = numValueOf.intValue();
            int i = this.P.LIZJ;
            for (int i2 = 0; i2 < i; i2++) {
                TextStickerEditText mEditText = getMEditText();
                Intrinsics.checkNotNull(mEditText);
                View titleLayout = getTitleLayout();
                if (titleLayout != null) {
                    top = titleLayout.getTop();
                } else {
                    top = 0;
                }
                TextCorrectResult textCorrectResult3 = this.Q;
                Intrinsics.checkNotNull(textCorrectResult3);
                List<ErrorTextDataRes> matches3 = textCorrectResult3.getMatches();
                if (matches3 != null && (errorTextDataRes2 = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches3, i2)) != null) {
                    offset = errorTextDataRes2.getOffset();
                } else {
                    offset = -1;
                }
                TextCorrectResult textCorrectResult4 = this.Q;
                Intrinsics.checkNotNull(textCorrectResult4);
                List<ErrorTextDataRes> matches4 = textCorrectResult4.getMatches();
                if (matches4 != null && (errorTextDataRes = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches4, i2)) != null) {
                    length = errorTextDataRes.getLength();
                } else {
                    length = 0;
                }
                RectF rectFLIZ = C847660X6z.LIZ(mEditText, top, offset, length);
                List<RectF> list2 = this.P.LIZIZ;
                if (list2 != null) {
                    ((ArrayList) list2).add(rectFLIZ);
                }
            }
        }
        invalidate();
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public List<TextStickerTextWrap> getTextWrapList() {
        TextStickerEditText textStickerEditText;
        List list;
        AbstractC737950SqM abstractC737950SqM;
        C733600SjL c733600SjL;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        Map<Integer, String> textMap;
        Collection<String> collectionValues;
        AbstractC737950SqM abstractC737950SqM2;
        C733600SjL c733600SjL2;
        C732290ShE c732290ShE2;
        TextTemplateStickerModel textTemplateStickerModel2;
        Template template;
        AbstractC737950SqM abstractC737950SqM3;
        C733600SjL c733600SjL3;
        C732290ShE c732290ShE3;
        TextTemplateStickerModel textTemplateStickerModel3;
        String resourceId;
        AbstractC737950SqM abstractC737950SqM4;
        C733600SjL c733600SjL4;
        C732290ShE c732290ShE4;
        TextTemplateStickerModel textTemplateStickerModel4;
        Map<Integer, String> textMap2;
        Collection<String> collectionValues2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerInputLayoutV3 [getTextWrapList]: getTextWrapList() = ");
        Template template2 = this.x1;
        List list2 = null;
        TextStickerEditText textStickerEditText2 = null;
        list2 = null;
        list2 = null;
        list2 = null;
        list2 = null;
        list2 = null;
        list2 = null;
        if (template2 != null) {
            textStickerEditText = template2.LJII;
        } else {
            textStickerEditText = null;
        }
        sb.append(C744300T1l.LIZLLL(getTextStructWrapList(), textStickerEditText));
        sb.append(' ');
        Template template3 = this.x1;
        if (template3 != null && (abstractC737950SqM4 = template3.LIZ) != null && (c733600SjL4 = abstractC737950SqM4.LIZLLL) != null && (c732290ShE4 = c733600SjL4.L) != null && (textTemplateStickerModel4 = c732290ShE4.LIZIZ) != null && (textMap2 = textTemplateStickerModel4.getTextMap()) != null && (collectionValues2 = textMap2.values()) != null) {
            list = CollectionsKt___CollectionsKt.toList(collectionValues2);
        } else {
            list = null;
        }
        sb.append(C744300T1l.LJIJ(list));
        StringBuilderCache.release(sb);
        if (this.v1 != null) {
            Template template4 = this.x1;
            if (template4 != null && (abstractC737950SqM2 = template4.LIZ) != null && (c733600SjL2 = abstractC737950SqM2.LIZLLL) != null && (c732290ShE2 = c733600SjL2.L) != null && (textTemplateStickerModel2 = c732290ShE2.LIZIZ) != null && textTemplateStickerModel2.getInPixelTemplate() && ((template = this.x1) == null || (abstractC737950SqM3 = template.LIZ) == null || (c733600SjL3 = abstractC737950SqM3.LIZLLL) == null || (c732290ShE3 = c733600SjL3.L) == null || (textTemplateStickerModel3 = c732290ShE3.LIZIZ) == null || (resourceId = textTemplateStickerModel3.getResourceId()) == null || resourceId.length() == 0)) {
                Template template5 = this.x1;
                if (template5 != null) {
                    textStickerEditText2 = template5.LJII;
                }
                return CollectionsKt__CollectionsJVMKt.listOf(C744300T1l.LIZLLL(getTextStructWrapList(), textStickerEditText2));
            }
            Template template6 = this.x1;
            if (template6 != null && (abstractC737950SqM = template6.LIZ) != null && (c733600SjL = abstractC737950SqM.LIZLLL) != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null && (textMap = textTemplateStickerModel.getTextMap()) != null && (collectionValues = textMap.values()) != null) {
                list2 = CollectionsKt___CollectionsKt.toList(collectionValues);
            }
            return C744300T1l.LJIJ(list2);
        }
        return super.getTextWrapList();
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3, com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LJIIJ() {
        TextStickerEditText mEditText;
        int bgColor;
        int bgColorMode;
        int iIntValue;
        String str;
        Function4<List<TextStickerTextWrap>, C737990SqQ, C1361440lQJ, Boolean, Unit> resultUnit = getResultUnit();
        if (resultUnit != null && (mEditText = getMEditText()) != null) {
            String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(getScene());
            if (strLIZLLL == null) {
                strLIZLLL = mEditText.getFontType();
            }
            Integer numValueOf = Integer.valueOf(getMColor().LIZ);
            int[] CIRCLE_COLOR_ARY = ColorSelectLayout.j;
            Intrinsics.checkNotNullExpressionValue(CIRCLE_COLOR_ARY, "CIRCLE_COLOR_ARY");
            C1361440lQJ c1361440lQJ = null;
            if (ArraysKt___ArraysKt.contains(CIRCLE_COLOR_ARY, numValueOf.intValue())) {
                bgColor = numValueOf.intValue();
            } else {
                bgColor = mEditText.getBgColor();
            }
            TextStickerEditText.FillMode fillMode = getMShade().LIZ;
            boolean z = true;
            if (fillMode != TextStickerEditText.FillMode.MODE_TEXT_NONE && fillMode != null) {
                bgColorMode = fillMode.getFlag();
            } else {
                bgColorMode = mEditText.getBgColorMode();
            }
            Integer numValueOf2 = Integer.valueOf(getMAlign().LIZIZ);
            if (numValueOf2.intValue() == 0) {
                iIntValue = mEditText.getAlign();
            } else {
                iIntValue = numValueOf2.intValue();
            }
            if (C744300T1l.LJIILJJIL(getTextWrapList())) {
                C738060SqX keva = getKeva();
                if (strLIZLLL == null) {
                    str = "default";
                } else {
                    str = strLIZLLL;
                }
                keva.getClass();
                keva.LIZ.storeString("last_selected_font_type_edit", str);
                getKeva().LIZ.storeInt("last_selected_font_color_edit", bgColor);
                getKeva().LIZ.storeInt("last_selected_font_shade_edit", bgColorMode);
                getKeva().LIZ.storeInt("last_selected_font_align_edit", iIntValue);
            }
            C737990SqQ c737990SqQ = new C737990SqQ(Integer.valueOf(bgColorMode), Integer.valueOf(bgColor), Integer.valueOf(iIntValue), strLIZLLL, Integer.valueOf(getFontSize()), 32);
            Effect effect = this.v1;
            if (effect != null) {
                c1361440lQJ = new C1361440lQJ(effect.getEffectId(), null, false, 0, null, null, null, null);
            }
            List<TextStickerTextWrap> textWrapList = getTextWrapList();
            if (this.P2 != EditTextState.GONE) {
                z = false;
            }
            resultUnit.invoke(textWrapList, c737990SqQ, c1361440lQJ, Boolean.valueOf(z));
        }
        super.LJIIJ();
        LJJ();
    }

    public final void setCancel(C0X6G c0x6g) {
        this.b2 = c0x6g;
    }

    public final void setCurrentCategoryResponse(EffectCategoryModel effectCategoryModel) {
        this.u1 = effectCategoryModel;
    }

    public final void setMentionHash(MentionHash mentionHash) {
        this.T1 = mentionHash;
    }

    public final void setNewStyle(C0X6I c0x6i) {
        this.P1 = c0x6i;
    }

    public final void setOffsetX(float f) {
        this.G3 = f;
    }

    public final void setOffsetY(float f) {
        this.H3 = f;
    }

    public final void setStyle(C677900Qbh c677900Qbh) {
        this.L1 = c677900Qbh;
    }

    public final void setTabTitle(C0X6F c0x6f) {
        this.V1 = c0x6f;
    }

    public final void setTemplate(Template template) {
        this.x1 = template;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public BaseTextStickerInputLayoutV3.Font LJIILLIIL(boolean z) {
        return new C1370970lfg(this);
    }

    public final void setCurEditState(EditTextState editTextState) {
        Intrinsics.checkNotNullParameter(editTextState, "<set-?>");
        this.P2 = editTextState;
    }

    public final void setEditData(IEditDataDelegate iEditDataDelegate) throws JSONException {
        this.N = iEditDataDelegate;
        MentionHash mentionHash = this.T1;
        if (mentionHash != null) {
            mentionHash.LIZJ();
        }
    }

    public final void setEditModel(VideoPublishEditModel videoPublishEditModel) throws JSONException {
        this.f12831O = videoPublishEditModel;
        MentionHash mentionHash = this.T1;
        if (mentionHash != null) {
            mentionHash.LIZJ();
        }
    }

    public final void setScale(float f) {
        if (f == 0.0f) {
            return;
        }
        this.C3 = f;
    }

    public final void setTextTemplateShowConfig(C1355040lFz config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Template template = this.x1;
        if (template != null) {
            template.LJIIL = config;
        }
    }

    public final void LJJIIZ(final RectF rectF) {
        if (rectF == null) {
            View mInputLayout = getMInputLayout();
            if (mInputLayout != null) {
                TimonTransmit.android_view_View_post(mInputLayout, new Runnable() { // from class: X.0lOq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view;
                        View view2;
                        FrameLayout frameLayout;
                        TextStickerInputLayoutV3.Template template = this.a.getTemplate();
                        if (template != null && (frameLayout = template.LJIL) != null) {
                            frameLayout.setVisibility(4);
                        }
                        TextStickerInputLayoutV3.Template template2 = this.a.getTemplate();
                        if (template2 != null && (view2 = template2.LJJ) != null) {
                            view2.setVisibility(8);
                        }
                        TextStickerInputLayoutV3.Template template3 = this.a.getTemplate();
                        if (template3 != null && (view = template3.LJIIJ) != null) {
                            view.setVisibility(4);
                        }
                    }
                });
                return;
            }
            return;
        }
        final View mInputLayout2 = getMInputLayout();
        if (mInputLayout2 != null) {
            mInputLayout2.setVisibility(4);
            Template template = this.x1;
            if (template != null) {
                template.LJIILJJIL = rectF;
            }
            TimonTransmit.android_view_View_post(mInputLayout2, new Runnable() { // from class: X.0StL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout frameLayout;
                    Object parent;
                    AbstractC737950SqM abstractC737950SqM;
                    C733600SjL c733600SjL;
                    TextTemplateStickerRenderV2 textTemplateStickerRenderV2;
                    C734700Sl7 c734700Sl7LJJIII;
                    TextStickerInputLayoutV3.Template template2;
                    FrameLayout frameLayout2;
                    TextStickerInputLayoutV3.Template template3 = this.a.getTemplate();
                    if (template3 != null && (frameLayout = template3.LJIL) != null) {
                        TextStickerInputLayoutV3 textStickerInputLayoutV3 = this.a;
                        View view = mInputLayout2;
                        RectF rectF2 = rectF;
                        if (textStickerInputLayoutV3.getCurEffect() != null && ((!textStickerInputLayoutV3.LJJII() || !EnableVideoTemplateProceedEditOfOneClickFilmFix3250.LIZ()) && (template2 = textStickerInputLayoutV3.getTemplate()) != null && (frameLayout2 = template2.LJIL) != null)) {
                            frameLayout2.setVisibility(8);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
                        TextStickerInputLayoutV3.Template template4 = textStickerInputLayoutV3.getTemplate();
                        ViewGroup viewGroup = null;
                        if (template4 != null && (abstractC737950SqM = template4.LIZ) != null && (c733600SjL = abstractC737950SqM.LIZLLL) != null && (textTemplateStickerRenderV2 = c733600SjL.L0) != null && (c734700Sl7LJJIII = textTemplateStickerRenderV2.LJJIII()) != null) {
                            parent = c734700Sl7LJJIII.getParent();
                        } else {
                            parent = null;
                        }
                        if (parent instanceof ViewGroup) {
                            viewGroup = (ViewGroup) parent;
                        }
                        float f = rectF2.top - r6[1];
                        C736350Snm.LIZ.getClass();
                        frameLayout.setY(f + C736350Snm.LJIIJ(viewGroup));
                        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = (int) rectF2.width();
                            layoutParams.height = (int) rectF2.height();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                    }
                    mInputLayout2.setVisibility(0);
                    TextStickerInputLayoutV3.Template template5 = this.a.getTemplate();
                    if (template5 != null) {
                        template5.LJFF(rectF);
                    }
                }
            });
        }
    }

    public final void LJJIJ(CharSequence charSequence) {
        TextStickerEditText textStickerEditText;
        Editable text;
        CharSequence hint;
        TextStickerEditText textStickerEditText2;
        Template template = this.x1;
        if (template != null && (textStickerEditText = template.LJII) != null && (text = textStickerEditText.getText()) != null) {
            if (charSequence != null && charSequence.length() != 0) {
                Template template2 = this.x1;
                if (template2 != null && (textStickerEditText2 = template2.LJII) != null) {
                    hint = textStickerEditText2.getHint();
                } else {
                    hint = null;
                }
                if (!Intrinsics.areEqual(charSequence, hint)) {
                    text.replace(0, text.length(), charSequence);
                    return;
                }
            }
            text.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3, com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public void setTextStickerInputMobListener(InterfaceC709600Rlj listener) {
        AbstractC737950SqM abstractC737950SqM;
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.setTextStickerInputMobListener(listener);
        Template template = this.x1;
        if (template != null && (abstractC737950SqM = template.LIZ) != null) {
            abstractC737950SqM.LJFF = listener;
        }
        MentionHash mentionHash = this.T1;
        if (mentionHash != null) {
            C1636250sZY c1636250sZY = mentionHash.LIZJ;
            if (c1636250sZY != null) {
                c1636250sZY.LIZJ = listener;
            }
            HashTagModule hashTagModule = mentionHash.LIZLLL;
            if (hashTagModule != null) {
                hashTagModule.LJII = listener;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LJI(int i) {
        ConstraintLayout constraintLayout;
        View view;
        View view2 = this.V0;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        MentionHash mentionHash = this.T1;
        if (mentionHash != null && (view = mentionHash.LJI) != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.bottomMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
        }
        MentionHash mentionHash2 = this.T1;
        if (mentionHash2 != null && (constraintLayout = mentionHash2.LJ) != null) {
            ViewGroup.LayoutParams layoutParams3 = constraintLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams3.bottomMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, marginLayoutParams3);
        }
        getKeva().LJFF(i);
    }

    public final void LJJIII(String eventFrom) {
        InterfaceC709600Rlj mTextStickerInputMobListener;
        boolean z;
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        if (this.d && (mTextStickerInputMobListener = getMTextStickerInputMobListener()) != null) {
            List<TextStickerTextWrap> textWrapList = getTextWrapList();
            Integer numValueOf = Integer.valueOf(getTemplateUsed());
            Boolean boolValueOf = Boolean.valueOf(getTextSizeChanged());
            if (!getMShade().LIZJ && !getMAlign().LIZLLL && !getMColor().LIZJ) {
                z = false;
            } else {
                z = true;
            }
            mTextStickerInputMobListener.LJ(textWrapList, eventFrom, numValueOf, boolValueOf, Boolean.valueOf(z), Boolean.valueOf(getMFont().LIZIZ));
            mTextStickerInputMobListener.LIZLLL(getAtCount(), getHashTagCount());
        }
    }

    public final void setCurEffect(Effect effect) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        this.v1 = effect;
        if (getTabState() == BaseTextStickerInputLayoutV3.TabState.TEMPLATE && !LJJII()) {
            if (effect == null) {
                setEditTextState(EditTextState.DISPLAY);
            } else {
                setEditTextState(EditTextState.GONE);
            }
        }
        Template template = this.x1;
        if (template != null) {
            template.LJ(effect);
        }
        if (effect == null) {
            LJJIIZ(null);
            MentionHash mentionHash = this.T1;
            if (mentionHash != null && (imageView4 = mentionHash.LIZIZ) != null) {
                imageView4.setAlpha(1.0f);
            }
            MentionHash mentionHash2 = this.T1;
            if (mentionHash2 != null && (imageView3 = mentionHash2.LIZ) != null) {
                imageView3.setAlpha(1.0f);
            }
        } else {
            MentionHash mentionHash3 = this.T1;
            if (mentionHash3 != null && (imageView2 = mentionHash3.LIZIZ) != null) {
                imageView2.setAlpha(0.34f);
            }
            MentionHash mentionHash4 = this.T1;
            if (mentionHash4 != null && (imageView = mentionHash4.LIZ) != null) {
                imageView.setAlpha(0.34f);
            }
        }
        Template template2 = this.x1;
        if (template2 != null) {
            template2.LJFF = 0;
        }
    }

    public final void LJJIL(boolean z) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View mRootView;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ObjectAnimator objectAnimatorOfFloat;
        View mRootView2 = getMRootView();
        if (mRootView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView2, R.id.bx6)) != null && (mRootView = getMRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.bx7)) != null) {
            float alpha = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getAlpha();
            float alpha2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getAlpha();
            if (z) {
                if (!this.o3) {
                    this.o3 = true;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    if (alpha != 1.0f) {
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", alpha, 1.0f);
                        if (objectAnimatorOfFloat2 != null) {
                            objectAnimatorOfFloat2.setDuration(300L);
                            objectAnimatorOfFloat2.start();
                        }
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.03ZI
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
                            }
                        });
                    }
                    if (alpha2 != 0.0f) {
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", alpha2, 0.0f);
                        if (objectAnimatorOfFloat3 != null) {
                            objectAnimatorOfFloat3.setDuration(300L);
                            objectAnimatorOfFloat3.start();
                        }
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.04XM
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.o3) {
                return;
            }
            this.o3 = false;
            if (alpha != 0.0f) {
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", alpha, 0.0f);
                if (objectAnimatorOfFloat4 != null) {
                    objectAnimatorOfFloat4.setDuration(300L);
                    objectAnimatorOfFloat4.start();
                }
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.03Yf
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
                    }
                });
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            if (alpha2 == 1.0f || (objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", alpha2, 1.0f)) == null) {
                return;
            }
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setEditTextState(com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3.EditTextState r7) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3.setEditTextState(com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3$EditTextState):void");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Number numberValueOf;
        InterfaceC1386040m3z interfaceC1386040m3z;
        RectF rectF;
        int iLJIIL;
        int top;
        float height;
        float f;
        float fLJ;
        String originalText;
        List<ErrorTextDataRes> matches;
        ErrorTextDataRes errorTextDataRes;
        List<Replacements> replacements;
        Replacements replacements2;
        List<ErrorTextDataRes> matches2;
        ErrorTextDataRes errorTextDataRes2;
        int i;
        String value;
        List<ErrorTextDataRes> matches3;
        ErrorTextDataRes errorTextDataRes3;
        List<Replacements> replacements3;
        Replacements replacements4;
        float fLJIIL;
        boolean z;
        int top2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        TextErrorConstraintView textErrorConstraintView = this.R;
        if (textErrorConstraintView != null) {
            textErrorConstraintView.invalidate();
        }
        C0X73 c0x73 = this.P;
        if (c0x73.LJ >= 2) {
            c0x73.LIZ = false;
        }
        if (getMEditText() == null) {
            return;
        }
        TextStickerEditText mEditText = getMEditText();
        Intrinsics.checkNotNull(mEditText);
        int lineCount = mEditText.getLineCount();
        int i2 = this.P.LJFF;
        TextStickerEditText mEditText2 = getMEditText();
        boolean z2 = true;
        if (mEditText2 != null) {
            numberValueOf = Float.valueOf(mEditText2.getTextSize());
        } else {
            numberValueOf = 1;
        }
        if (lineCount <= i2 / numberValueOf.intValue() && this.P.LIZ) {
            TextErrorConstraintView textErrorConstraintView2 = this.R;
            if (textErrorConstraintView2 != null) {
                TextStickerEditText mEditText3 = getMEditText();
                Intrinsics.checkNotNull(mEditText3);
                C0X73 c0x732 = this.P;
                boolean z3 = this.L0;
                boolean z4 = this.P0;
                InterfaceC1386040m3z interfaceC1386040m3z2 = this.S;
                if (interfaceC1386040m3z2 != null && interfaceC1386040m3z2.isShowing()) {
                    z = true;
                } else {
                    z = false;
                }
                View view = this.V0;
                if (view != null) {
                    view.getTop();
                }
                View titleLayout = getTitleLayout();
                if (titleLayout != null) {
                    top2 = titleLayout.getTop();
                } else {
                    top2 = 0;
                }
                textErrorConstraintView2.LIZ(mEditText3, c0x732, z3, z4, z, top2, this.Q, getMTextStickerInputMobListener());
            }
            if (this.P.LIZLLL != -1 && (interfaceC1386040m3z = this.S) != null && !interfaceC1386040m3z.isShowing()) {
                C0X73 c0x733 = this.P;
                List<RectF> list = c0x733.LIZIZ;
                if (list == null || (rectF = (RectF) CollectionsKt___CollectionsKt.getOrNull(list, c0x733.LIZLLL)) == null) {
                    rectF = new RectF();
                }
                float f2 = rectF.bottom;
                InterfaceC1386040m3z interfaceC1386040m3z3 = this.S;
                if (interfaceC1386040m3z3 != null) {
                    iLJIIL = interfaceC1386040m3z3.LJIIL();
                } else {
                    iLJIIL = 0;
                }
                float f3 = f2 + iLJIIL;
                View view2 = this.V0;
                if (view2 != null) {
                    top = view2.getTop();
                } else {
                    top = 0;
                }
                if (f3 <= top - 16.0f) {
                    z2 = false;
                }
                int iWidth = (int) ((rectF.left + (rectF.width() * 0.5f)) - (getWidth() * 0.5f));
                if (z2) {
                    height = rectF.top;
                    f = 8.0f;
                } else {
                    height = rectF.bottom - getHeight();
                    f = 24.0f;
                }
                int i3 = (int) (height - f);
                float fLJ2 = 0.0f;
                if (z2) {
                    View view3 = this.W;
                    if (view3 != null) {
                        view3.setRotationX(180.0f);
                    }
                    View view4 = this.W;
                    if (view4 != null) {
                        InterfaceC1386040m3z interfaceC1386040m3z4 = this.S;
                        if (interfaceC1386040m3z4 != null) {
                            fLJIIL = interfaceC1386040m3z4.LJIIL();
                        } else {
                            fLJIIL = 0.0f;
                        }
                        view4.setTranslationY(fLJIIL - 2.0f);
                    }
                }
                float fWidth = rectF.left + (rectF.width() * 0.5f);
                if (this.S != null) {
                    fLJ = r3.LJ() * 0.5f;
                } else {
                    fLJ = 0.0f;
                }
                float f4 = fWidth - fLJ;
                float fWidth2 = rectF.left + (rectF.width() * 0.5f);
                if (this.S != null) {
                    fLJ2 = r3.LJ() * 0.5f;
                }
                float f5 = fWidth2 + fLJ2;
                if (f4 < 16.0f) {
                    iWidth += (int) (16.0f - f4);
                    View view5 = this.W;
                    if (view5 != null) {
                        view5.setTranslationX(f4 - 16.0f);
                    }
                } else if (f5 > getWidth() - 16.0f) {
                    iWidth += (int) ((getWidth() - 16.0f) - f5);
                    View view6 = this.W;
                    if (view6 != null) {
                        view6.setTranslationX((f5 + 16.0f) - getWidth());
                    }
                }
                TextView textView = this.U;
                String value2 = null;
                if (textView != null) {
                    TextCorrectResult textCorrectResult = this.Q;
                    if (textCorrectResult != null && (matches3 = textCorrectResult.getMatches()) != null && (errorTextDataRes3 = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches3, this.P.LIZLLL)) != null && (replacements3 = errorTextDataRes3.getReplacements()) != null && (replacements4 = (Replacements) CollectionsKt___CollectionsKt.getOrNull(replacements3, 0)) != null) {
                        value = replacements4.getValue();
                    } else {
                        value = null;
                    }
                    textView.setText(value);
                }
                InterfaceC1386040m3z interfaceC1386040m3z5 = this.S;
                if (interfaceC1386040m3z5 != null) {
                    if (z2) {
                        i = 48;
                    } else {
                        i = 80;
                    }
                    interfaceC1386040m3z5.LJII(this, i, true, 0.0f, iWidth, i3);
                }
                InterfaceC709600Rlj mTextStickerInputMobListener = getMTextStickerInputMobListener();
                if (mTextStickerInputMobListener != null) {
                    TextCorrectResult textCorrectResult2 = this.Q;
                    if (textCorrectResult2 != null && (matches2 = textCorrectResult2.getMatches()) != null && (errorTextDataRes2 = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches2, this.P.LIZLLL)) != null) {
                        originalText = errorTextDataRes2.getOriginalText();
                    } else {
                        originalText = null;
                    }
                    TextCorrectResult textCorrectResult3 = this.Q;
                    if (textCorrectResult3 != null && (matches = textCorrectResult3.getMatches()) != null && (errorTextDataRes = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches, this.P.LIZLLL)) != null && (replacements = errorTextDataRes.getReplacements()) != null && (replacements2 = (Replacements) CollectionsKt___CollectionsKt.getOrNull(replacements, 0)) != null) {
                        value2 = replacements2.getValue();
                    }
                    mTextStickerInputMobListener.LJIILL("show", originalText, value2);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public final void LJIJJ(View view) throws JSONException {
        TextView textView;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC1386040m3z interfaceC1386040m3zLIZ;
        TextSizeSlider textSizeSlider;
        String creationId;
        EditContextModel editContextModel;
        TextPaint paint;
        TextPaint paint2;
        TextPaint paint3;
        TextStickerEditText textStickerEditText;
        InterfaceC737870SqE shortVideoContext;
        EditContextModel editContextModel2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ConstraintLayout constraintLayout;
        Object parent;
        View view2;
        HashTagMentionEditText hashTagMentionEditText;
        if (view == null) {
            return;
        }
        TextErrorConstraintView textErrorConstraintView = (TextErrorConstraintView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0bp_res_0x7f0aaba7);
        if (textErrorConstraintView != null) {
            this.R = textErrorConstraintView;
        }
        View view3 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0f4a, (ViewGroup) null);
        this.T = viewInflate;
        if (viewInflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uav);
        } else {
            textView = null;
        }
        this.U = textView;
        View view4 = this.T;
        if (view4 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.uaw);
        } else {
            textView2 = null;
        }
        this.V = textView2;
        View view5 = this.T;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ua1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.W = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZJ = C703150RbK.LIZJ(context);
        if (activityLIZJ != null) {
            C1386130m48 c1386130m48 = new C1386130m48();
            C1386110m46 c1386110m46 = c1386130m48.LIZ;
            c1386110m46.LIZLLL = false;
            c1386110m46.LJJII = true;
            View view6 = this.T;
            Intrinsics.checkNotNull(view6);
            c1386130m48.LIZLLL(view6);
            C1386110m46 c1386110m462 = c1386130m48.LIZ;
            c1386110m462.LJFF = false;
            c1386110m462.LJIIZILJ = false;
            c1386110m462.LJ = true;
            c1386110m462.LJJ = new InterfaceC1386190m4E() { // from class: X.0lw3
                @Override // X.InterfaceC1386190m4E
                public final void bubbleDismiss() {
                    this.LIZ.LJJIIJZLJL();
                }
            };
            c1386110m462.LJJI = new InterfaceC1386200m4F() { // from class: X.0lw4
                @Override // X.InterfaceC1386200m4F
                public final void bubbleShow() {
                    this.LIZ.getClass();
                }
            };
            interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activityLIZJ, 1028, c1386130m48);
        } else {
            interfaceC1386040m3zLIZ = null;
        }
        this.S = interfaceC1386040m3zLIZ;
        TextView textView3 = this.U;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS54S0100000_17(this, 54));
        }
        TextView textView4 = this.V;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS54S0100000_17(this, 55));
        }
        C1360650lP2 mAlign = getMAlign();
        InterfaceC1360630lP0 interfaceC1360630lP0 = new InterfaceC1360630lP0() { // from class: X.0lP1
            @Override // X.InterfaceC1360630lP0
            public final void LIZ() {
                this.LIZ.getTextCorrectConfig();
            }
        };
        mAlign.getClass();
        mAlign.LIZJ = interfaceC1360630lP0;
        setTitleLayout(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zub));
        this.V0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_d_res_0x7f0ac440);
        TextStickerEditText mEditText = getMEditText();
        if ((mEditText instanceof HashTagMentionEditText) && (hashTagMentionEditText = (HashTagMentionEditText) mEditText) != null) {
            hashTagMentionEditText.setConstrainHeight(true);
        }
        View mRootView = getMRootView();
        if (mRootView != null && (textSizeSlider = (TextSizeSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id._0du_res_0x7f0aabfe)) != null) {
            if (this.f9673J) {
                textSizeSlider.setAttachToRight(true);
            }
            textSizeSlider.setMobCallback(new ALambdaS954S0100000_17(this, 50));
            if (this.f9673J) {
                ImageView imageView = getMReadText().LIZ;
                if (imageView != null) {
                    parent = imageView.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof View) && (view2 = (View) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04iE
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view7) {
                            ViewEventTracker.onViewClick(view7);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view7);
                            } else {
                                OperateMonitor.onClick(view7, ViewOnClickListenerC1213904iE.class.getName());
                                LIZ(this, view7);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1213904iE viewOnClickListenerC1213904iE, View view7) {
                            String simpleName;
                            viewOnClickListenerC1213904iE.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1213904iE.toString());
                                    sb.append(',');
                                    if (view7 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view7.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$initOtherView$6$2", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$initOtherView$6$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ptx);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: X.04iF
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view7) {
                            ViewEventTracker.onViewClick(view7);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view7);
                            } else {
                                OperateMonitor.onClick(view7, ViewOnClickListenerC1214004iF.class.getName());
                                LIZ(this, view7);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1214004iF viewOnClickListenerC1214004iF, View view7) {
                            String simpleName;
                            viewOnClickListenerC1214004iF.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1214004iF.toString());
                                    sb.append(',');
                                    if (view7 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view7.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$initOtherView$6$3", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$initOtherView$6$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                View mInputLayout = getMInputLayout();
                if (mInputLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mInputLayout, new ACListenerS40S0100000_2(this, 4057));
                }
            } else {
                View mRootView2 = getMRootView();
                if (mRootView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView2, R.id._0dv_res_0x7f0aabff)) != null) {
                    ViewParent parent2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent();
                    if ((parent2 instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) parent2) != null) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        constraintSet.clone(constraintLayout);
                        constraintSet.clear(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getId(), 7);
                        constraintSet.connect(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getId(), 6, 0, 6);
                        constraintSet.applyTo(constraintLayout);
                    }
                }
                View mInputLayout2 = getMInputLayout();
                if (mInputLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mInputLayout2, new ACListenerS40S0100000_2(this, 4058));
                }
            }
        } else {
            textSizeSlider = null;
        }
        this.b1 = textSizeSlider;
        View mInputLayout3 = getMInputLayout();
        if (mInputLayout3 != null) {
            mInputLayout3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0QcO
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view7, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    Editable text;
                    this.a.invalidate();
                    TextStickerEditText mEditText2 = this.a.getMEditText();
                    if (mEditText2 != null && (text = mEditText2.getText()) != null && text.length() != 0) {
                        this.a.getTextCorrectConfig();
                    }
                }
            });
        }
        final MentionHash mentionHash = new MentionHash();
        this.T1 = mentionHash;
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mjd);
        mentionHash.LIZ = imageView2;
        if (imageView2 != null) {
            TimonTransmit.android_view_View_post(imageView2, new Runnable() { // from class: X.0SuJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Boolean boolValueOf;
                    IEditDataDelegate editData;
                    InterfaceC737310SpK interfaceC737310SpKLJLLILLLL;
                    ImageView imageView3;
                    InterfaceC737310SpK interfaceC737310SpKLJLLILLLL2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addMentionImageView = ");
                    sb.append(mentionHash.LIZ);
                    sb.append(" editModel?.isFromECommerce() = ");
                    VideoPublishEditModel editModel = this.getEditModel();
                    Boolean boolValueOf2 = null;
                    if (editModel != null) {
                        boolValueOf = Boolean.valueOf(VideoPublishEditModelExt.LJJIJIL(editModel));
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    sb.append(" editData?.projType?.isFromCommerce() = ");
                    IEditDataDelegate editData2 = this.getEditData();
                    if (editData2 != null && (interfaceC737310SpKLJLLILLLL2 = editData2.LJLLILLLL()) != null) {
                        boolValueOf2 = Boolean.valueOf(interfaceC737310SpKLJLLILLLL2.LJIL());
                    }
                    sb.append(boolValueOf2);
                    StringBuilderCache.release(sb);
                    VideoPublishEditModel editModel2 = this.getEditModel();
                    if (((editModel2 != null && VideoPublishEditModelExt.LJJIJIL(editModel2)) || ((editData = this.getEditData()) != null && (interfaceC737310SpKLJLLILLLL = editData.LJLLILLLL()) != null && interfaceC737310SpKLJLLILLLL.LJIL())) && (imageView3 = mentionHash.LIZ) != null) {
                        imageView3.setVisibility(8);
                    }
                }
            });
        }
        C1473905j4.LJ(mentionHash.LIZ, new ALambdaS847S0100000_16(this, 877));
        ImageView imageView3 = mentionHash.LIZ;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS30S0200000_17(this, mentionHash, 11));
        }
        ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mi_);
        mentionHash.LIZIZ = imageView4;
        C1473905j4.LJ(imageView4, new ALambdaS847S0100000_16(this, 878));
        ImageView imageView5 = mentionHash.LIZIZ;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new ACListenerS30S0200000_17(this, mentionHash, 12));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl_hashtag_sug_tab_parent);
        mentionHash.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2ez_res_0x7f0ab8d0);
            if (textView5 != null) {
                textView5.setText(StyleRecommendTextManager.LIZ(5));
            }
            HashTagStickerListView hashTagStickerListView = (HashTagStickerListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kii);
            mentionHash.LJII = hashTagStickerListView;
            if (hashTagStickerListView != null) {
                hashTagStickerListView.setCommonMobParams(new ALambdaS848S0100000_17(this, 255));
            }
            HashTagStickerListView hashTagStickerListView2 = mentionHash.LJII;
            if (hashTagStickerListView2 != null) {
                hashTagStickerListView2.setOnHashTagItemClickListener(new C0U3E<C0U4F>() { // from class: X.1EHN
                    @Override // X.C0U3E
                    public final void LJJII(View view7, int i, C0U4F c0u4f) {
                        HashTagModule hashTagModule;
                        if (c0u4f != null && c0u4f.LIZ != null && (hashTagModule = mentionHash.LIZLLL) != null) {
                            AVChallenge aVChallenge = c0u4f.LIZ;
                            Intrinsics.checkNotNullExpressionValue(aVChallenge, "getChallenge(...)");
                            hashTagModule.LIZ(aVChallenge);
                        }
                    }
                });
            }
            HashTagStickerListView hashTagStickerListView3 = mentionHash.LJII;
            if (hashTagStickerListView3 != null) {
                hashTagStickerListView3.setOnHashTagCanShowListener(new C0U3G() { // from class: X.1AAa
                    @Override // X.C0U3G
                    public final boolean LJIIIZ() {
                        if (this.a.getTabState() != BaseTextStickerInputLayoutV3.TabState.HASH_SUG) {
                            return true;
                        }
                        return false;
                    }
                });
            }
            HashTagStickerListView hashTagStickerListView4 = mentionHash.LJII;
            if (hashTagStickerListView4 != null) {
                hashTagStickerListView4.setVisibility(0);
            }
            mentionHash.LIZJ();
        }
        mentionHash.LJ = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl_mention_sug_tab_parent);
        TextStickerEditText mEditText2 = getMEditText();
        Intrinsics.checkNotNull(mEditText2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText");
        mentionHash.LIZJ = new C1636250sZY((HashTagMentionEditText) mEditText2, new TextStickerInputLayoutV3$MentionHash$initView$7(mentionHash, this));
        TextStickerEditText mEditText3 = getMEditText();
        Intrinsics.checkNotNull(mEditText3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText");
        HashTagModule hashTagModule = new HashTagModule((HashTagMentionEditText) mEditText3, new C1EHO() { // from class: X.1AAZ
            public BaseTextStickerInputLayoutV3.TabState a;

            @Override // X.C1EHO
            public final void LJJ() {
                mentionHash.LJIIIZ = false;
            }

            @Override // X.C1EHO
            public final boolean LJJI() {
                return mentionHash.LJIIIZ;
            }

            @Override // X.C1EHO
            public final int LJIJJ() {
                InterfaceC2179151AAc stickerCountCallback = this.getStickerCountCallback();
                if (stickerCountCallback != null) {
                    return stickerCountCallback.LIZ();
                }
                return 0;
            }

            @Override // X.C1EHO
            public final boolean LJIJI() {
                switch (C1AAW.LIZ[this.getTabState().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    default:
                        return false;
                }
            }

            @Override // X.C1EHO
            public final void LJIIZILJ(String str) {
                mentionHash.getClass();
                HashTagStickerListView hashTagStickerListView5 = mentionHash.LJII;
                if (hashTagStickerListView5 != null) {
                    hashTagStickerListView5.LIZLLL(str);
                }
            }

            @Override // X.C1EHO
            public final void LJIJJLI(boolean z) {
                BaseTextStickerInputLayoutV3.TabState tabState;
                if (z) {
                    if (this.getTabState() == BaseTextStickerInputLayoutV3.TabState.TEMPLATE) {
                        return;
                    }
                    BaseTextStickerInputLayoutV3.TabState tabState2 = this.getTabState();
                    BaseTextStickerInputLayoutV3.TabState tabState3 = BaseTextStickerInputLayoutV3.TabState.HASH_SUG;
                    if (tabState2 != tabState3) {
                        this.a = this.getTabState();
                    }
                    TextStickerInputLayoutV3 textStickerInputLayoutV3 = this;
                    if (textStickerInputLayoutV3.f9673J) {
                        textStickerInputLayoutV3.LJJIZ(BaseTextStickerInputLayoutV3.TabState.STYLE, false, false);
                    }
                    this.LJJIZ(tabState3, false, false);
                    return;
                }
                if (this.getTabState() == BaseTextStickerInputLayoutV3.TabState.HASH_SUG && (tabState = this.a) != null) {
                    TextStickerInputLayoutV3 textStickerInputLayoutV32 = this;
                    Intrinsics.checkNotNull(tabState);
                    textStickerInputLayoutV32.LJJIZ(tabState, false, false);
                }
            }
        });
        mentionHash.LIZLLL = hashTagModule;
        IEditDataDelegate editData = getEditData();
        if (editData == null || (shortVideoContext = editData.getShortVideoContext()) == null || (editContextModel2 = shortVideoContext.getEditContextModel()) == null || (creationId = editContextModel2.getCreationId()) == null) {
            VideoPublishEditModel editModel = getEditModel();
            if (editModel != null && (editContextModel = editModel.getEditContextModel()) != null) {
                creationId = editContextModel.getCreationId();
            } else {
                creationId = null;
            }
        }
        hashTagModule.LJ = creationId;
        C677900Qbh c677900Qbh = this.L1;
        if (c677900Qbh == null) {
            c677900Qbh = new C677900Qbh(this);
        }
        this.L1 = c677900Qbh;
        C677900Qbh style = c677900Qbh.LJ.getStyle();
        if (style != null) {
            style.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ll_template_tab_style);
        }
        c677900Qbh.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mpp);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS29S0200000_16(c677900Qbh, c677900Qbh.LJ, 61));
        }
        ImageView imageView6 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7__res_0x7f0a1f81);
        c677900Qbh.LIZLLL = imageView6;
        if (imageView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView6, new ACListenerS29S0200000_16(c677900Qbh, c677900Qbh.LJ, 62));
        }
        c677900Qbh.LIZJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d8a);
        C0X6I c0x6i = this.P1;
        if (c0x6i == null) {
            c0x6i = new C0X6I();
        }
        this.P1 = c0x6i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dqr);
        c0x6i.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new View.OnClickListener() { // from class: X.04iG
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    ViewEventTracker.onViewClick(view7);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view7);
                    } else {
                        OperateMonitor.onClick(view7, ViewOnClickListenerC1214104iG.class.getName());
                        LIZ(this, view7);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1214104iG viewOnClickListenerC1214104iG, View view7) {
                    String simpleName;
                    viewOnClickListenerC1214104iG.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1214104iG.toString());
                            sb.append(',');
                            if (view7 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view7.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$NewStyle$initView$1", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$NewStyle$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C0X6G c0x6g = this.b2;
        if (c0x6g == null) {
            c0x6g = new C0X6G(this);
        }
        this.b2 = c0x6g;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5b);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS40S0100000_2(c0x6g.LIZIZ, 4065));
            C1473905j4.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ATListenerS251S0000000_17(2));
            view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        }
        c0x6g.LIZ = view3;
        View view7 = getMSure().LIZ;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS40S0100000_2(this, 4059));
        }
        View mRootView3 = getMRootView();
        if (mRootView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mRootView3, new ACListenerS40S0100000_2(this, 4060));
        }
        C0X6F c0x6f = this.V1;
        if (c0x6f == null) {
            c0x6f = new C0X6F(this);
        }
        this.V1 = c0x6f;
        c0x6f.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rl_text_sticker_input_layout_template_tab);
        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3d__res_0x7f0abf02);
        c0x6f.LIZIZ = textView6;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS40S0100000_2(c0x6f.LJII, 4061));
        }
        TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3d__res_0x7f0abf03);
        c0x6f.LIZJ = textView7;
        if (textView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS40S0100000_2(c0x6f.LJII, 4062));
        }
        c0x6f.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_c_res_0x7f0ac43f);
        final Template template = this.x1;
        if (template == null) {
            template = new Template();
        }
        this.x1 = template;
        template.LIZLLL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl_template_tab_template);
        template.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl_template_tab_template_input);
        TextStickerEditText textStickerEditText2 = (TextStickerEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hyf);
        template.LJII = textStickerEditText2;
        if (textStickerEditText2 != null) {
            final TextStickerInputLayoutV3 textStickerInputLayoutV3 = TextStickerInputLayoutV3.this;
            textStickerEditText2.addTextChangedListener(new TextWatcher(textStickerInputLayoutV3) { // from class: X.0Sqi
                public final /* synthetic */ TextStickerInputLayoutV3 b;

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                /* JADX WARN: Removed duplicated region for block: B:52:0x00a7  */
                @Override // android.text.TextWatcher
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void afterTextChanged(android.text.Editable r8) {
                    /*
                        Method dump skipped, instructions count: 231
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C738170Sqi.afterTextChanged(android.text.Editable):void");
                }

                {
                    this.b = textStickerInputLayoutV3;
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3d7_res_0x7f0abeff);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS30S0200000_17(TextStickerInputLayoutV3.this, template, 13));
        }
        template.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3ej_res_0x7f0abf0f);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._37e_res_0x7f0ac3a0);
        template.LJIL = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(TextStickerInputLayoutV3.this, 4063));
        }
        template.LJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._37f_res_0x7f0ac3a1);
        TextStickerEditText mEditText4 = getMEditText();
        if (mEditText4 != null) {
            mEditText4.addTextChangedListener(new C288270BBm() { // from class: X.0T3n
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    Integer numValueOf;
                    TextStickerInputLayoutV3.Template template2;
                    TextStickerInputLayoutV3.Template template3;
                    TextStickerEditText textStickerEditText3;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TextStickerInputLayoutV3 [afterTextChanged]:1 ");
                    sb.append((Object) editable);
                    sb.append(" tabState = ");
                    sb.append(this.a.getTabState());
                    sb.append(" template?.currentIndex = ");
                    TextStickerInputLayoutV3.Template template4 = this.a.getTemplate();
                    if (template4 != null) {
                        numValueOf = Integer.valueOf(template4.LJFF);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    if (this.a.getTabState() == BaseTextStickerInputLayoutV3.TabState.STYLE && (template2 = this.a.getTemplate()) != null && template2.LJFF == 0 && (template3 = this.a.getTemplate()) != null && (textStickerEditText3 = template3.LJII) != null) {
                        textStickerEditText3.setText(editable);
                    }
                    final TextStickerInputLayoutV3 textStickerInputLayoutV32 = this.a;
                    if (textStickerInputLayoutV32.H0) {
                        return;
                    }
                    String strValueOf = String.valueOf(editable);
                    String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
                    TextCorrectionApi textCorrectionApi = (TextCorrectionApi) CreativeNetworkFactory.LIZ(strLIZIZ, TextCorrectionApi.class, 1112, null);
                    String strLIZJ = C2325508x8.LIZJ(new String[]{strValueOf});
                    Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(...)");
                    textCorrectionApi.getErrorText(strLIZJ, ProfileManager.VERSION, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TextCorrectionResponse>() { // from class: X.0lix
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            C418520GMl c418520GMl = C418520GMl.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("TextStickerInputLayoutV3.kt: getErrorText error: ");
                            sb2.append(e.getMessage());
                            C1G59.LJI(c418520GMl, StringBuilderCache.release(sb2));
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(TextCorrectionResponse textCorrectionResponse) {
                            String str;
                            InterfaceC709600Rlj mTextStickerInputMobListener;
                            List<ErrorTextDataRes> matches;
                            TextCorrectionResponse t2 = textCorrectionResponse;
                            Intrinsics.checkNotNullParameter(t2, "t");
                            TextStickerInputLayoutV3 textStickerInputLayoutV33 = textStickerInputLayoutV32;
                            List<String> data = t2.getData();
                            int size = 0;
                            if (data != null) {
                                str = (String) CollectionsKt___CollectionsKt.getOrNull(data, 0);
                            } else {
                                str = null;
                            }
                            textStickerInputLayoutV33.Q = (TextCorrectResult) C2325508x8.LIZ(str, TextCorrectResult.class);
                            TextCorrectResult textCorrectResult = textStickerInputLayoutV32.Q;
                            if (textCorrectResult != null && (matches = textCorrectResult.getMatches()) != null) {
                                size = matches.size();
                            }
                            TextStickerInputLayoutV3 textStickerInputLayoutV34 = textStickerInputLayoutV32;
                            if (size > textStickerInputLayoutV34.P.LIZJ && (mTextStickerInputMobListener = textStickerInputLayoutV34.getMTextStickerInputMobListener()) != null) {
                                mTextStickerInputMobListener.LJIIIZ();
                            }
                            TextStickerInputLayoutV3 textStickerInputLayoutV35 = textStickerInputLayoutV32;
                            textStickerInputLayoutV35.P0 = true;
                            textStickerInputLayoutV35.getTextCorrectConfig();
                        }
                    });
                    this.a.invalidate();
                    TextStickerInputLayoutV3 textStickerInputLayoutV33 = this.a;
                    textStickerInputLayoutV33.P0 = false;
                    textStickerInputLayoutV33.getTextCorrectConfig();
                    this.a.LJJIIJZLJL();
                }

                @Override // X.C288270BBm, android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    List<ErrorTextDataRes> matches;
                    TextCorrectResult textCorrectResult = this.a.Q;
                    if (textCorrectResult != null && (matches = textCorrectResult.getMatches()) != null) {
                        for (ErrorTextDataRes errorTextDataRes : matches) {
                            if (i <= errorTextDataRes.getOffset()) {
                                errorTextDataRes.setOffset((errorTextDataRes.getOffset() + i3) - i2);
                            }
                        }
                    }
                    TextStickerInputLayoutV3 textStickerInputLayoutV32 = this.a;
                    boolean z = true;
                    if (i2 != 1 || i3 != 0) {
                        z = false;
                    }
                    textStickerInputLayoutV32.L0 = z;
                }
            });
        }
        Template template2 = this.x1;
        if (template2 != null && (textStickerEditText = template2.LJII) != null) {
            textStickerEditText.addTextChangedListener(new C288270BBm() { // from class: X.0T2F
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    boolean z;
                    Integer numValueOf;
                    TextStickerInputLayoutV3.Template template3;
                    TextStickerEditText mEditText5;
                    TextStickerInputLayoutV3 textStickerInputLayoutV32 = this.a;
                    BaseTextStickerInputLayoutV3.TabState tabState = textStickerInputLayoutV32.getTabState();
                    BaseTextStickerInputLayoutV3.TabState tabState2 = BaseTextStickerInputLayoutV3.TabState.TEMPLATE_INPUT;
                    if (tabState == tabState2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    textStickerInputLayoutV32.g1 = z;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TextStickerInputLayoutV3 [afterTextChanged]:2 ");
                    sb.append((Object) editable);
                    sb.append(" tabState = ");
                    sb.append(this.a.getTabState());
                    sb.append("  template?.currentIndex = ");
                    TextStickerInputLayoutV3.Template template4 = this.a.getTemplate();
                    if (template4 != null) {
                        numValueOf = Integer.valueOf(template4.LJFF);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    if (this.a.getTabState() == tabState2 && (template3 = this.a.getTemplate()) != null && template3.LJFF == 0 && (mEditText5 = this.a.getMEditText()) != null) {
                        mEditText5.setText(editable);
                    }
                }
            });
        }
        TextStickerEditText mEditText5 = getMEditText();
        if (mEditText5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mEditText5, new ACListenerS40S0100000_2(this, 4064));
        }
        TextStickerEditText mEditText6 = getMEditText();
        if (mEditText6 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mEditText6, new ATListenerS626S0100000_20(this, 16));
        }
        this.g2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zb1);
        this.C2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zb2);
        this.v2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zb3);
        View view8 = this.g2;
        if (view8 != null) {
            C1373670lk2.LJ(view8, 300, new ALambdaS884S0100000_53(this, 79));
        }
        this.p2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_7_res_0x7f0aab40);
        this.G2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_8_res_0x7f0aab41);
        this.x2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_9_res_0x7f0aab42);
        View view9 = this.p2;
        if (view9 != null) {
            C1373670lk2.LJ(view9, 300, new ALambdaS884S0100000_53(this, 80));
        }
        this.u2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jf1);
        this.H2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jf2);
        this.y2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jf3);
        DmtTextView dmtTextView = this.v2;
        if (dmtTextView != null && (paint3 = dmtTextView.getPaint()) != null) {
            paint3.setFakeBoldText(true);
        }
        DmtTextView dmtTextView2 = this.x2;
        if (dmtTextView2 != null && (paint2 = dmtTextView2.getPaint()) != null) {
            paint2.setFakeBoldText(true);
        }
        DmtTextView dmtTextView3 = this.y2;
        if (dmtTextView3 != null && (paint = dmtTextView3.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        View view10 = this.u2;
        if (view10 != null) {
            C1373670lk2.LJ(view10, 300, new ALambdaS884S0100000_53(this, 81));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerInputLayoutV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LJIIIZ(int i, Bundle bundle) {
        InterfaceC709600Rlj mTextStickerInputMobListener = getMTextStickerInputMobListener();
        if (mTextStickerInputMobListener != null) {
            mTextStickerInputMobListener.LJIIIIZZ(i);
        }
    }

    public final void LJJJI(int i, Effect effect) {
        TextTemplateCategoryDetailViewPagerAdapter textTemplateCategoryDetailViewPagerAdapterLIZLLL;
        C1355080lG3 c1355080lG3;
        MutableLiveData<Pair<Effect, Integer>> mutableLiveData;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Template template = this.x1;
        if (template != null && (textTemplateCategoryDetailViewPagerAdapterLIZLLL = template.LIZLLL()) != null && (c1355080lG3 = textTemplateCategoryDetailViewPagerAdapterLIZLLL.a) != null && (mutableLiveData = c1355080lG3.c) != null) {
            mutableLiveData.setValue(TuplesKt.to(effect, Integer.valueOf(i)));
        }
    }

    public final void LJJIIZI(RectF rectF, Iterable<? extends List<Float>> boxes) {
        FrameLayout frameLayout;
        AbstractC737950SqM abstractC737950SqM;
        C733600SjL c733600SjL;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2;
        C734700Sl7 c734700Sl7LJJIII;
        ViewParent parent;
        View view;
        View view2;
        View view3;
        View view4;
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Intrinsics.checkNotNullParameter(boxes, "boxes");
        Template template = this.x1;
        if (template != null && (frameLayout = template.LJIL) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            Template template2 = this.x1;
            if (template2 != null && (abstractC737950SqM = template2.LIZ) != null && (c733600SjL = abstractC737950SqM.LIZLLL) != null && (textTemplateStickerRenderV2 = c733600SjL.L0) != null && (c734700Sl7LJJIII = textTemplateStickerRenderV2.LJJIII()) != null && (parent = c734700Sl7LJJIII.getParent()) != null) {
                ViewGroup viewGroup = (ViewGroup) parent;
                for (List<Float> list : boxes) {
                    float fFloatValue = list.get(0).floatValue();
                    float fFloatValue2 = list.get(1).floatValue();
                    float fFloatValue3 = list.get(2).floatValue();
                    float fFloatValue4 = list.get(3).floatValue();
                    C736350Snm.LIZ.getClass();
                    float f = 2;
                    float fLJ = ((fFloatValue3 - fFloatValue) * C736350Snm.LJ(viewGroup) * this.C3 * 0.5f) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    float fLIZJ = ((fFloatValue4 - fFloatValue2) * C736350Snm.LIZJ(viewGroup) * this.C3 * 0.5f) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    View view5 = new View(getContext());
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) fLJ, (int) fLIZJ);
                    layoutParams.leftMargin = (int) (((C733960Sjv.LIZ(fFloatValue, (int) (C736350Snm.LJ(viewGroup) * this.C3)) + this.G3) - rectF.left) + (((C736350Snm.LJIIJJI(viewGroup) - C736350Snm.LJ(viewGroup)) * this.C3) / f));
                    layoutParams.topMargin = (int) (((C733960Sjv.LIZIZ(fFloatValue4, (int) (C736350Snm.LIZJ(viewGroup) * this.C3)) + this.H3) - rectF.top) + (((viewGroup.getHeight() - C736350Snm.LIZJ(viewGroup)) * this.C3) / f));
                    frameLayout.addView(view5, layoutParams);
                    frameLayout.setClipToPadding(false);
                    float f2 = 1;
                    frameLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                if (frameLayout.getChildCount() <= 1) {
                    frameLayout.setBackground(getContext().getDrawable(R.drawable.__res_0x7f080543));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS54S0100000_17(this, 56));
                    Template template3 = this.x1;
                    if (template3 != null && (view4 = template3.LJJ) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(frameLayout, 4056));
                    }
                    Template template4 = this.x1;
                    if (template4 != null && (view3 = template4.LJJ) != null) {
                        view3.setVisibility(0);
                        float y = frameLayout.getY();
                        int i = P3;
                        view3.setY(y - i);
                        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                        if (layoutParams2 != null) {
                            int i2 = i * 2;
                            layoutParams2.width = ((int) rectF.width()) + i2;
                            layoutParams2.height = ((int) rectF.height()) + i2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, null);
                frameLayout.setBackground(null);
                int childCount = frameLayout.getChildCount();
                for (final int i3 = 0; i3 < childCount; i3++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, i3);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(getContext().getDrawable(R.drawable.__res_0x7f080543));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, new View.OnClickListener() { // from class: X.0Sqf
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view6) {
                            ViewEventTracker.onViewClick(view6);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view6);
                            } else {
                                OperateMonitor.onClick(view6, ViewOnClickListenerC738140Sqf.class.getName());
                                LIZ(this, view6);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC738140Sqf viewOnClickListenerC738140Sqf, View view6) {
                            Map<Integer, String> textMap;
                            String str;
                            AbstractC737950SqM abstractC737950SqM2;
                            C733600SjL c733600SjL2;
                            C732290ShE c732290ShE;
                            TextTemplateStickerModel textTemplateStickerModel;
                            AbstractC737950SqM abstractC737950SqM3;
                            C733600SjL c733600SjL3;
                            C732290ShE c732290ShE2;
                            TextTemplateStickerModel textTemplateStickerModel2;
                            TextStickerInputLayoutV3.Template template5 = viewOnClickListenerC738140Sqf.a.getTemplate();
                            if (template5 != null) {
                                template5.LJFF = i3;
                            }
                            TextStickerInputLayoutV3.Template template6 = viewOnClickListenerC738140Sqf.a.getTemplate();
                            String simpleName = null;
                            if (template6 != null && (abstractC737950SqM3 = template6.LIZ) != null && (c733600SjL3 = abstractC737950SqM3.LIZLLL) != null && (c732290ShE2 = c733600SjL3.L) != null && (textTemplateStickerModel2 = c732290ShE2.LIZIZ) != null) {
                                textMap = textTemplateStickerModel2.getTextMap();
                            } else {
                                textMap = null;
                            }
                            TextStickerInputLayoutV3.Template template7 = viewOnClickListenerC738140Sqf.a.getTemplate();
                            if (template7 != null && (abstractC737950SqM2 = template7.LIZ) != null && (c733600SjL2 = abstractC737950SqM2.LIZLLL) != null && (c732290ShE = c733600SjL2.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
                                TextStickerInputLayoutV3 textStickerInputLayoutV3 = viewOnClickListenerC738140Sqf.a;
                                int i4 = i3;
                                textStickerInputLayoutV3.LJJIJIL(textTemplateStickerModel.getTemplateAlignModes().get(Integer.valueOf(i4)), textTemplateStickerModel.getTemplateTextColors().get(Integer.valueOf(i4)), textTemplateStickerModel.getTemplateTextModes().get(Integer.valueOf(i4)), textTemplateStickerModel.getTemplateFontTypes().get(Integer.valueOf(i4)));
                            }
                            TextStickerInputLayoutV3 textStickerInputLayoutV32 = viewOnClickListenerC738140Sqf.a;
                            if (textMap == null || (str = textMap.get(Integer.valueOf(i3))) == null) {
                                str = "";
                            }
                            textStickerInputLayoutV32.LJJIJ(str);
                            viewOnClickListenerC738140Sqf.a.LJJIZ(BaseTextStickerInputLayoutV3.TabState.TEMPLATE_INPUT, false, false);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC738140Sqf.toString());
                                    sb.append(',');
                                    if (view6 != null) {
                                        simpleName = view6.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$refreshBoundingBox$5$1", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$refreshBoundingBox$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                Template template5 = this.x1;
                if (template5 != null && (view2 = template5.LJJ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, null);
                }
                Template template6 = this.x1;
                if (template6 != null && (view = template6.LJJ) != null) {
                    view.setVisibility(0);
                    view.setY(frameLayout.getY());
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.width = (int) rectF.width();
                        layoutParams3.height = (int) rectF.height();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout
    public final void LJ(boolean z, int i, Bundle bundle) {
        InterfaceC709600Rlj mTextStickerInputMobListener = getMTextStickerInputMobListener();
        if (mTextStickerInputMobListener != null) {
            mTextStickerInputMobListener.LJFF(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStickerInputLayoutV3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.P = new C0X73();
        this.P2 = EditTextState.DISPLAY;
        this.V2 = new ArrayList<>();
        this.C3 = 1.0f;
    }

    public final void LJJIZ(BaseTextStickerInputLayoutV3.TabState tabState, boolean z, boolean z2) {
        Editable text;
        Editable text2;
        TextStickerEditText mEditText;
        Editable text3;
        Template template;
        TextStickerEditText textStickerEditText;
        TextStickerEditText textStickerEditText2;
        InterfaceC1360550lOs interfaceC1360550lOs;
        InterfaceC709600Rlj mTextStickerInputMobListener;
        Template template2;
        ConstraintLayout constraintLayout;
        View view;
        View view2;
        ViewGroup viewGroup;
        View view3;
        C1370980lfh c1370980lfh;
        ViewGroup viewGroup2;
        View view4;
        C0X6F c0x6f;
        View view5;
        String str;
        String str2;
        Template template3;
        C1361440lQJ c1361440lQJ;
        Template template4;
        Object obj;
        EffectCategoryModel effectCategoryModel;
        String str3;
        TrackExtKt$asTrackingContext$4 trackExtKt$asTrackingContext$4LJ;
        AbstractC737950SqM abstractC737950SqM;
        CategoryTabLayout categoryTabLayout;
        C1374850llw curSelectedTab;
        InterfaceC1360550lOs interfaceC1360550lOs2;
        TextStickerEditText textStickerEditText3;
        String string;
        Editable text4;
        ConstraintLayout constraintLayout2;
        View view6;
        Template template5;
        View view7;
        View view8;
        View view9;
        View view10;
        InterfaceC1360550lOs interfaceC1360550lOs3;
        InterfaceC709600Rlj mTextStickerInputMobListener2;
        InterfaceC1360550lOs interfaceC1360550lOs4;
        ConstraintLayout constraintLayout3;
        View view11;
        View view12;
        View view13;
        C0X6F c0x6f2;
        View view14;
        ConstraintLayout constraintLayout4;
        View view15;
        C1370980lfh c1370980lfh2;
        ViewGroup viewGroup3;
        View view16;
        ViewGroup viewGroup4;
        View view17;
        View view18;
        View view19;
        ConstraintLayout constraintLayout5;
        View view20;
        View view21;
        ViewGroup viewGroup5;
        View view22;
        View view23;
        ConstraintLayout constraintLayout6;
        View view24;
        View view25;
        ViewGroup viewGroup6;
        View view26;
        View view27;
        ConstraintLayout constraintLayout7;
        View view28;
        View view29;
        ViewGroup viewGroup7;
        View view30;
        C1370980lfh c1370980lfh3;
        boolean zLIZJ;
        View view31;
        View view32;
        if (z || tabState != getTabState()) {
            getTabState();
            int[] iArr = C1AAT.LIZ;
            int i = iArr[tabState.ordinal()];
            if (i != 1) {
                if (i != 4) {
                    if (i != 7) {
                        View view33 = this.g2;
                        if (view33 != null) {
                            view33.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ac));
                        }
                        DmtTextView dmtTextView = this.v2;
                        if (dmtTextView != null) {
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
                        }
                        ImageView imageView = this.C2;
                        if (imageView != null) {
                            imageView.setBackgroundResource(R.drawable.__res_0x7f0806ad);
                        }
                        View view34 = this.p2;
                        if (view34 != null) {
                            view34.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ac));
                        }
                        DmtTextView dmtTextView2 = this.x2;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
                        }
                        ImageView imageView2 = this.G2;
                        if (imageView2 != null) {
                            imageView2.setBackgroundResource(R.drawable.__res_0x7f0806af);
                        }
                        View view35 = this.u2;
                        if (view35 != null) {
                            view35.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ac));
                        }
                        DmtTextView dmtTextView3 = this.y2;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
                        }
                        ImageView imageView3 = this.H2;
                        if (imageView3 != null) {
                            imageView3.setBackgroundResource(R.drawable.__res_0x7f0806ab);
                        }
                    } else {
                        View view36 = this.g2;
                        if (view36 != null) {
                            view36.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ac));
                        }
                        DmtTextView dmtTextView4 = this.v2;
                        if (dmtTextView4 != null) {
                            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
                        }
                        ImageView imageView4 = this.C2;
                        if (imageView4 != null) {
                            imageView4.setBackgroundResource(R.drawable.__res_0x7f0806ad);
                        }
                        View view37 = this.p2;
                        if (view37 != null) {
                            view37.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ac));
                        }
                        DmtTextView dmtTextView5 = this.x2;
                        if (dmtTextView5 != null) {
                            dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
                        }
                        ImageView imageView5 = this.G2;
                        if (imageView5 != null) {
                            imageView5.setBackgroundResource(R.drawable.__res_0x7f0806af);
                        }
                        View view38 = this.u2;
                        if (view38 != null) {
                            view38.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ad));
                        }
                        DmtTextView dmtTextView6 = this.y2;
                        if (dmtTextView6 != null) {
                            dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0614f0));
                        }
                        ImageView imageView6 = this.H2;
                        if (imageView6 != null) {
                            imageView6.setBackgroundResource(R.drawable.__res_0x7f0806ac);
                        }
                    }
                } else {
                    View view39 = this.g2;
                    if (view39 != null) {
                        view39.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ad));
                    }
                    DmtTextView dmtTextView7 = this.v2;
                    if (dmtTextView7 != null) {
                        dmtTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0614f0));
                    }
                    ImageView imageView7 = this.C2;
                    if (imageView7 != null) {
                        imageView7.setBackgroundResource(R.drawable.__res_0x7f0806ae);
                    }
                    View view40 = this.p2;
                    if (view40 != null) {
                        view40.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ac));
                    }
                    DmtTextView dmtTextView8 = this.x2;
                    if (dmtTextView8 != null) {
                        dmtTextView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
                    }
                    ImageView imageView8 = this.G2;
                    if (imageView8 != null) {
                        imageView8.setBackgroundResource(R.drawable.__res_0x7f0806af);
                    }
                    View view41 = this.u2;
                    if (view41 != null) {
                        view41.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ac));
                    }
                    DmtTextView dmtTextView9 = this.y2;
                    if (dmtTextView9 != null) {
                        dmtTextView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
                    }
                    ImageView imageView9 = this.H2;
                    if (imageView9 != null) {
                        imageView9.setBackgroundResource(R.drawable.__res_0x7f0806ab);
                    }
                }
            } else {
                View view42 = this.g2;
                if (view42 != null) {
                    view42.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ac));
                }
                DmtTextView dmtTextView10 = this.v2;
                if (dmtTextView10 != null) {
                    dmtTextView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
                }
                ImageView imageView10 = this.C2;
                if (imageView10 != null) {
                    imageView10.setBackgroundResource(R.drawable.__res_0x7f0806ad);
                }
                View view43 = this.p2;
                if (view43 != null) {
                    view43.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ad));
                }
                DmtTextView dmtTextView11 = this.x2;
                if (dmtTextView11 != null) {
                    dmtTextView11.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0614f0));
                }
                ImageView imageView11 = this.G2;
                if (imageView11 != null) {
                    imageView11.setBackgroundResource(R.drawable.__res_0x7f0806b0);
                }
                View view44 = this.u2;
                if (view44 != null) {
                    view44.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0805ac));
                }
                DmtTextView dmtTextView12 = this.y2;
                if (dmtTextView12 != null) {
                    dmtTextView12.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
                }
                ImageView imageView12 = this.H2;
                if (imageView12 != null) {
                    imageView12.setBackgroundResource(R.drawable.__res_0x7f0806ab);
                }
            }
            BaseTextStickerInputLayoutV3.TabState tabState2 = getTabState();
            setTabState(tabState);
            String str4 = null;
            switch (iArr[tabState.ordinal()]) {
                case 1:
                    if (this.v1 == null) {
                        setEditTextState(EditTextState.DISPLAY);
                    }
                    LIZLLL(false);
                    Template template6 = this.x1;
                    if (template6 != null) {
                        template6.LIZJ();
                    }
                    C0X6F c0x6f3 = this.V1;
                    if (c0x6f3 != null && (view5 = c0x6f3.LIZ) != null) {
                        view5.setVisibility(0);
                    }
                    BaseTextStickerInputLayoutV3.TabState tabState3 = BaseTextStickerInputLayoutV3.TabState.NULL;
                    if (tabState2 != tabState3 && (c0x6f = this.V1) != null) {
                        c0x6f.LIZIZ();
                    }
                    C0X6I c0x6i = this.P1;
                    if (c0x6i != null && (view4 = c0x6i.LIZ) != null) {
                        view4.setVisibility(8);
                    }
                    BaseTextStickerInputLayoutV3.Font mFont = getMFont();
                    if ((mFont instanceof C1370980lfh) && (c1370980lfh = (C1370980lfh) mFont) != null && (viewGroup2 = c1370980lfh.LJFF) != null) {
                        viewGroup2.setVisibility(8);
                    }
                    C677900Qbh c677900Qbh = this.L1;
                    if (c677900Qbh != null && (view3 = c677900Qbh.LIZIZ) != null) {
                        view3.setVisibility(0);
                    }
                    Template template7 = this.x1;
                    if (template7 != null && (viewGroup = template7.LIZLLL) != null) {
                        viewGroup.setVisibility(0);
                    }
                    Template template8 = this.x1;
                    if (template8 != null && (view2 = template8.LJ) != null) {
                        view2.setVisibility(8);
                    }
                    MentionHash mentionHash = this.T1;
                    if (mentionHash != null && (view = mentionHash.LJI) != null) {
                        view.setVisibility(8);
                    }
                    MentionHash mentionHash2 = this.T1;
                    if (mentionHash2 != null && (constraintLayout = mentionHash2.LJ) != null) {
                        constraintLayout.setVisibility(8);
                    }
                    if (tabState2 == tabState3 && ((template2 = this.x1) == null || !template2.LJIJ)) {
                        setEditTextState(EditTextState.GONE);
                        Template template9 = this.x1;
                        if (template9 != null) {
                            template9.LJ(null);
                        }
                    }
                    Template template10 = this.x1;
                    if (template10 != null) {
                        template10.LJII(new ALambdaS860S0100000_29(this, 743));
                    }
                    if (!z && (mTextStickerInputMobListener = getMTextStickerInputMobListener()) != null) {
                        mTextStickerInputMobListener.LJI("template");
                    }
                    Template template11 = this.x1;
                    if (template11 != null && (interfaceC1360550lOs = template11.LIZJ) != null) {
                        interfaceC1360550lOs.LIZLLL(false);
                    }
                    if (tabState2 == BaseTextStickerInputLayoutV3.TabState.STYLE) {
                        Template template12 = this.x1;
                        if (template12 != null && (textStickerEditText2 = template12.LJII) != null) {
                            text = textStickerEditText2.getText();
                        } else {
                            text = null;
                        }
                        TextStickerEditText mEditText2 = getMEditText();
                        if (mEditText2 != null) {
                            text2 = mEditText2.getText();
                        } else {
                            text2 = null;
                        }
                        if (!Intrinsics.areEqual(text, text2) && (mEditText = getMEditText()) != null && (text3 = mEditText.getText()) != null && (template = this.x1) != null && (textStickerEditText = template.LJII) != null) {
                            textStickerEditText.setText(text3);
                        }
                    }
                    Template template13 = this.x1;
                    if (template13 != null) {
                        template13.LJFF(null);
                        break;
                    }
                    break;
                case 2:
                    View titleLayout = getTitleLayout();
                    if (titleLayout != null) {
                        titleLayout.setVisibility(0);
                    }
                    if (z2) {
                        Template template14 = this.x1;
                        if (template14 != null) {
                            template14.LIZJ();
                        }
                        LJJIL(false);
                    }
                    C0X6F c0x6f4 = this.V1;
                    if (c0x6f4 != null && (view10 = c0x6f4.LIZ) != null) {
                        view10.setVisibility(0);
                    }
                    C677900Qbh c677900Qbh2 = this.L1;
                    if (c677900Qbh2 != null && (view9 = c677900Qbh2.LIZIZ) != null) {
                        view9.setVisibility(8);
                    }
                    Template template15 = this.x1;
                    if (template15 != null && (view8 = template15.LJ) != null) {
                        view8.setVisibility(0);
                    }
                    Template template16 = this.x1;
                    if (template16 != null && (view7 = template16.LJIIJ) != null) {
                        view7.setVisibility(4);
                    }
                    if (!z2 && (template5 = this.x1) != null) {
                        template5.LJIIJ = null;
                    }
                    MentionHash mentionHash3 = this.T1;
                    if (mentionHash3 != null && (view6 = mentionHash3.LJI) != null) {
                        view6.setVisibility(8);
                    }
                    MentionHash mentionHash4 = this.T1;
                    if (mentionHash4 != null && (constraintLayout2 = mentionHash4.LJ) != null) {
                        constraintLayout2.setVisibility(8);
                    }
                    Template template17 = this.x1;
                    if (template17 != null) {
                        TextStickerEditText textStickerEditText4 = template17.LJII;
                        if (textStickerEditText4 != null && (text4 = textStickerEditText4.getText()) != null) {
                            string = text4.toString();
                        } else {
                            string = null;
                        }
                        template17.LJIIIIZZ = string;
                    }
                    Template template18 = this.x1;
                    if (template18 != null && (textStickerEditText3 = template18.LJII) != null) {
                        textStickerEditText3.requestFocus();
                    }
                    Template template19 = this.x1;
                    if (template19 != null && (interfaceC1360550lOs2 = template19.LIZJ) != null) {
                        interfaceC1360550lOs2.LIZLLL(true);
                    }
                    LJIIL(findFocus());
                    Template template20 = this.x1;
                    if (template20 != null) {
                        template20.LJFF(null);
                    }
                    InterfaceC709600Rlj mTextStickerInputMobListener3 = getMTextStickerInputMobListener();
                    if (mTextStickerInputMobListener3 != null) {
                        Effect effect = this.v1;
                        Template template21 = this.x1;
                        if (template21 != null && (categoryTabLayout = template21.LJIILL) != null && (curSelectedTab = categoryTabLayout.getCurSelectedTab()) != null) {
                            obj = curSelectedTab.LIZ;
                        } else {
                            obj = null;
                        }
                        if (obj instanceof EffectCategoryModel) {
                            effectCategoryModel = (EffectCategoryModel) obj;
                        } else {
                            effectCategoryModel = null;
                        }
                        Template template22 = this.x1;
                        if (template22 != null && (abstractC737950SqM = template22.LIZ) != null && Intrinsics.areEqual(abstractC737950SqM.LJFF(), Boolean.TRUE)) {
                            str3 = ProfileManager.VERSION;
                        } else {
                            str3 = "0";
                        }
                        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_multi_lines_template", str3));
                        IEditDataDelegate iEditDataDelegate = this.N;
                        if (iEditDataDelegate != null) {
                            trackExtKt$asTrackingContext$4LJ = C0T61.LJ(iEditDataDelegate);
                        } else {
                            trackExtKt$asTrackingContext$4LJ = null;
                        }
                        mTextStickerInputMobListener3.onTextTemplateEvent("text_template_edit", effect, effectCategoryModel, mapMapOf, trackExtKt$asTrackingContext$4LJ);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TextStickerInputLayoutV3 [switchToTab]: isFromPixelTemplateNormalTextSticker() = ");
                    sb.append(LJJIFFI());
                    sb.append(" templateRequest = ");
                    sb.append(this.H1);
                    sb.append(" templateRequest!!.tabId = ");
                    C1361440lQJ c1361440lQJ2 = this.H1;
                    if (c1361440lQJ2 != null) {
                        str = c1361440lQJ2.LJI;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sb.append(" templateRequest?.effectId = ");
                    C1361440lQJ c1361440lQJ3 = this.H1;
                    if (c1361440lQJ3 != null) {
                        str2 = c1361440lQJ3.LIZ;
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    StringBuilderCache.release(sb);
                    if ((tabState2 == BaseTextStickerInputLayoutV3.TabState.NULL || (template4 = this.x1) == null || template4.LJIJI == null) && z2 && (template3 = this.x1) != null) {
                        template3.LJII(new ALambdaS860S0100000_29(this, 744));
                    }
                    if (LJJI() && (c1361440lQJ = this.H1) != null && c1361440lQJ.LIZ != null && this.v1 == null) {
                        Effect effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                        C1361440lQJ c1361440lQJ4 = this.H1;
                        if (c1361440lQJ4 != null) {
                            str4 = c1361440lQJ4.LIZ;
                        }
                        Intrinsics.checkNotNull(str4);
                        effect2.setEffectId(str4);
                        setCurEffect(effect2);
                    }
                    setEditTextState(EditTextState.GONE);
                    break;
                case 3:
                    C1371290lgC c1371290lgC = getMFont().LIZ;
                    if (c1371290lgC != null) {
                        c1371290lgC.LJFF();
                    }
                    View titleLayout2 = getTitleLayout();
                    if (titleLayout2 != null) {
                        titleLayout2.setVisibility(0);
                    }
                    C0X6F c0x6f5 = this.V1;
                    if (c0x6f5 != null && (view14 = c0x6f5.LIZ) != null) {
                        view14.setVisibility(0);
                    }
                    if (tabState2 != BaseTextStickerInputLayoutV3.TabState.NULL && (c0x6f2 = this.V1) != null) {
                        c0x6f2.LIZ();
                    }
                    C677900Qbh c677900Qbh3 = this.L1;
                    if (c677900Qbh3 != null && (view13 = c677900Qbh3.LIZIZ) != null) {
                        view13.setVisibility(0);
                    }
                    Template template23 = this.x1;
                    if (template23 != null && (view12 = template23.LJ) != null) {
                        view12.setVisibility(8);
                    }
                    MentionHash mentionHash5 = this.T1;
                    if (mentionHash5 != null && (view11 = mentionHash5.LJI) != null) {
                        view11.setVisibility(8);
                    }
                    MentionHash mentionHash6 = this.T1;
                    if (mentionHash6 != null && (constraintLayout3 = mentionHash6.LJ) != null) {
                        constraintLayout3.setVisibility(8);
                    }
                    setEditTextState(EditTextState.INPUT);
                    LJIIL(findFocus());
                    if (this.v1 != null) {
                        LJJIL(false);
                        Template template24 = this.x1;
                        if (template24 != null && (interfaceC1360550lOs4 = template24.LIZJ) != null) {
                            interfaceC1360550lOs4.LJFF();
                        }
                    } else {
                        LJJIL(true);
                    }
                    if (!z && (mTextStickerInputMobListener2 = getMTextStickerInputMobListener()) != null) {
                        mTextStickerInputMobListener2.LJI("style");
                    }
                    Template template25 = this.x1;
                    if (template25 != null && (interfaceC1360550lOs3 = template25.LIZJ) != null) {
                        interfaceC1360550lOs3.LIZLLL(false);
                    }
                    Template template26 = this.x1;
                    if (template26 != null) {
                        template26.LJFF(null);
                        break;
                    }
                    break;
                case 4:
                    if (this.v1 == null) {
                        setEditTextState(EditTextState.DISPLAY);
                    }
                    LIZLLL(false);
                    C0X6F c0x6f6 = this.V1;
                    if (c0x6f6 != null && (view19 = c0x6f6.LIZ) != null) {
                        view19.setVisibility(0);
                    }
                    C677900Qbh c677900Qbh4 = this.L1;
                    if (c677900Qbh4 != null && (view18 = c677900Qbh4.LIZIZ) != null) {
                        view18.setVisibility(0);
                    }
                    C0X6I c0x6i2 = this.P1;
                    if (c0x6i2 != null && (view17 = c0x6i2.LIZ) != null) {
                        view17.setVisibility(0);
                    }
                    Template template27 = this.x1;
                    if (template27 != null && (viewGroup4 = template27.LIZLLL) != null) {
                        viewGroup4.setVisibility(8);
                    }
                    Template template28 = this.x1;
                    if (template28 != null && (view16 = template28.LJ) != null) {
                        view16.setVisibility(8);
                    }
                    BaseTextStickerInputLayoutV3.Font mFont2 = getMFont();
                    if ((mFont2 instanceof C1370980lfh) && (c1370980lfh2 = (C1370980lfh) mFont2) != null && (viewGroup3 = c1370980lfh2.LJFF) != null) {
                        viewGroup3.setVisibility(8);
                    }
                    MentionHash mentionHash7 = this.T1;
                    if (mentionHash7 != null && (view15 = mentionHash7.LJI) != null) {
                        view15.setVisibility(8);
                    }
                    MentionHash mentionHash8 = this.T1;
                    if (mentionHash8 != null && (constraintLayout4 = mentionHash8.LJ) != null) {
                        constraintLayout4.setVisibility(8);
                    }
                    Template template29 = this.x1;
                    if (template29 != null) {
                        template29.LJFF(null);
                        break;
                    }
                    break;
                case 5:
                    C0X6F c0x6f7 = this.V1;
                    if (c0x6f7 != null && (view23 = c0x6f7.LIZ) != null) {
                        view23.setVisibility(8);
                    }
                    C677900Qbh c677900Qbh5 = this.L1;
                    if (c677900Qbh5 != null && (view22 = c677900Qbh5.LIZIZ) != null) {
                        view22.setVisibility(8);
                    }
                    Template template30 = this.x1;
                    if (template30 != null && (viewGroup5 = template30.LIZLLL) != null) {
                        viewGroup5.setVisibility(8);
                    }
                    Template template31 = this.x1;
                    if (template31 != null && (view21 = template31.LJ) != null) {
                        view21.setVisibility(8);
                    }
                    MentionHash mentionHash9 = this.T1;
                    if (mentionHash9 != null && (view20 = mentionHash9.LJI) != null) {
                        view20.setVisibility(8);
                    }
                    MentionHash mentionHash10 = this.T1;
                    if (mentionHash10 != null && (constraintLayout5 = mentionHash10.LJ) != null) {
                        constraintLayout5.setVisibility(0);
                    }
                    Template template32 = this.x1;
                    if (template32 != null) {
                        template32.LJFF(null);
                        break;
                    }
                    break;
                case 6:
                    C0X6F c0x6f8 = this.V1;
                    if (c0x6f8 != null && (view27 = c0x6f8.LIZ) != null) {
                        view27.setVisibility(8);
                    }
                    C677900Qbh c677900Qbh6 = this.L1;
                    if (c677900Qbh6 != null && (view26 = c677900Qbh6.LIZIZ) != null) {
                        view26.setVisibility(8);
                    }
                    Template template33 = this.x1;
                    if (template33 != null && (viewGroup6 = template33.LIZLLL) != null) {
                        viewGroup6.setVisibility(8);
                    }
                    Template template34 = this.x1;
                    if (template34 != null && (view25 = template34.LJ) != null) {
                        view25.setVisibility(8);
                    }
                    MentionHash mentionHash11 = this.T1;
                    if (mentionHash11 != null && (view24 = mentionHash11.LJI) != null) {
                        view24.setVisibility(0);
                    }
                    MentionHash mentionHash12 = this.T1;
                    if (mentionHash12 != null && (constraintLayout6 = mentionHash12.LJ) != null) {
                        constraintLayout6.setVisibility(8);
                    }
                    Template template35 = this.x1;
                    if (template35 != null) {
                        template35.LJFF(null);
                        break;
                    }
                    break;
                case 7:
                    if (this.v1 == null) {
                        setEditTextState(EditTextState.DISPLAY);
                    }
                    LIZLLL(false);
                    C0X6F c0x6f9 = this.V1;
                    if (c0x6f9 != null && (view32 = c0x6f9.LIZ) != null) {
                        view32.setVisibility(0);
                    }
                    C0X6I c0x6i3 = this.P1;
                    if (c0x6i3 != null && (view31 = c0x6i3.LIZ) != null) {
                        view31.setVisibility(8);
                    }
                    BaseTextStickerInputLayoutV3.Font mFont3 = getMFont();
                    if ((mFont3 instanceof C1370980lfh) && (c1370980lfh3 = (C1370980lfh) mFont3) != null) {
                        if (!c1370980lfh3.LJI) {
                            C1371290lgC c1371290lgC2 = c1370980lfh3.LIZ;
                            if (c1371290lgC2 != null) {
                                zLIZJ = c1371290lgC2.LIZJ(C0T36.LJIIIIZZ().LJI());
                            } else {
                                zLIZJ = false;
                            }
                            c1370980lfh3.LJI = zLIZJ;
                        }
                        ViewGroup viewGroup8 = c1370980lfh3.LJFF;
                        if (viewGroup8 != null) {
                            viewGroup8.setVisibility(0);
                        }
                    }
                    C677900Qbh c677900Qbh7 = this.L1;
                    if (c677900Qbh7 != null && (view30 = c677900Qbh7.LIZIZ) != null) {
                        view30.setVisibility(0);
                    }
                    Template template36 = this.x1;
                    if (template36 != null && (viewGroup7 = template36.LIZLLL) != null) {
                        viewGroup7.setVisibility(8);
                    }
                    Template template37 = this.x1;
                    if (template37 != null && (view29 = template37.LJ) != null) {
                        view29.setVisibility(8);
                    }
                    MentionHash mentionHash13 = this.T1;
                    if (mentionHash13 != null && (view28 = mentionHash13.LJI) != null) {
                        view28.setVisibility(8);
                    }
                    MentionHash mentionHash14 = this.T1;
                    if (mentionHash14 != null && (constraintLayout7 = mentionHash14.LJ) != null) {
                        constraintLayout7.setVisibility(8);
                    }
                    Template template38 = this.x1;
                    if (template38 != null) {
                        template38.LJFF(null);
                        break;
                    }
                    break;
            }
        }
        if (this.v1 == null) {
            LJJIL(true);
        } else {
            LJJIL(false);
        }
    }

    public final void LJJIJLIJ(C738000SqR c738000SqR, C737990SqQ c737990SqQ, C737920SqJ params, final Function2<? super List<TextStickerTextWrap>, ? super C737990SqQ, Unit> function2) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJIJL(c738000SqR, c737990SqQ, null, null, params, new Function4<List<? extends TextStickerTextWrap>, C737990SqQ, C1361440lQJ, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3$show$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends TextStickerTextWrap> list, C737990SqQ c737990SqQ2, C1361440lQJ c1361440lQJ, Boolean bool) {
                List<? extends TextStickerTextWrap> contentResult = list;
                C737990SqQ nativeResult = c737990SqQ2;
                Intrinsics.checkNotNullParameter(contentResult, "contentResult");
                Intrinsics.checkNotNullParameter(nativeResult, "nativeResult");
                function2.invoke(contentResult, nativeResult);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJJIJIL(Integer num, Integer num2, Integer num3, String str) {
        TextStickerEditText.FillMode fillMode;
        int iIntValue;
        if (str == null) {
            C1371290lgC c1371290lgC = getMFont().LIZ;
            if (c1371290lgC != null) {
                c1371290lgC.LJ();
            }
        } else {
            getMFont().LJFF(str);
            C1371290lgC c1371290lgC2 = getMFont().LIZ;
            if (c1371290lgC2 != null) {
                c1371290lgC2.LJFF();
            }
        }
        C744830T3m mShade = getMShade();
        if (num3 == null || (fillMode = TextStickerEditText.FillMode.getFillMode(num3.intValue() + 1)) == null) {
            fillMode = TextStickerEditText.FillMode.MODE_TEXT_NONE;
        }
        mShade.LIZLLL(fillMode);
        C1360650lP2 mAlign = getMAlign();
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue() + 1;
        } else {
            iIntValue = 0;
        }
        mAlign.LIZLLL(iIntValue);
        C1361390lQE mColor = getMColor();
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        mColor.LIZ = iIntValue2;
        mColor.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(X.C738000SqR r7, X.C737990SqQ r8, X.C1361440lQJ r9, java.lang.Boolean r10, X.C737920SqJ r11, kotlin.jvm.functions.Function4<? super java.util.List<com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap>, ? super X.C737990SqQ, ? super X.C1361440lQJ, ? super java.lang.Boolean, kotlin.Unit> r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3.LJJIJL(X.0SqR, X.0SqQ, X.0lQJ, java.lang.Boolean, X.0SqJ, kotlin.jvm.functions.Function4):void");
    }
}
