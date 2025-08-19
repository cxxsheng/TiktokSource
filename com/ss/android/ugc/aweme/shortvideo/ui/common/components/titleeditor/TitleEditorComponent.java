package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import X.AbstractC759000TjD;
import X.AbstractC770040U2l;
import X.C0GHI;
import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C0T53;
import X.C0T54;
import X.C0T62;
import X.C0TD5;
import X.C0TD6;
import X.C0TEC;
import X.C0TF3;
import X.C0TJP;
import X.C0TL3;
import X.C0TMB;
import X.C0TYL;
import X.C0U2Q;
import X.C0U2X;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C420420GTt;
import X.C427150GiE;
import X.C430240GnD;
import X.C430840GoB;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C706770RhA;
import X.C746350T9i;
import X.C755570Tdg;
import X.C757540Tgr;
import X.C758720Til;
import X.C758740Tin;
import X.C758790Tis;
import X.C758810Tiu;
import X.C758940Tj7;
import X.C758960Tj9;
import X.C759010TjE;
import X.C759080TjL;
import X.C759150TjS;
import X.C759580Tk9;
import X.C761500TnF;
import X.C761510TnG;
import X.C763440TqN;
import X.C763450TqO;
import X.C763460TqP;
import X.InterfaceC1882870yzK;
import X.InterfaceC497690JWy;
import X.InterfaceC529360Kih;
import X.InterfaceC680210QfQ;
import X.InterfaceC746230T8w;
import X.InterfaceC746870TBi;
import X.InterfaceC747030TBy;
import X.InterfaceC747040TBz;
import X.InterfaceC747680TEl;
import X.InterfaceC748890TJc;
import X.InterfaceC749380TKz;
import X.InterfaceC758850Tiy;
import X.InterfaceC758860Tiz;
import X.InterfaceC758870Tj0;
import X.InterfaceC758930Tj6;
import X.InterfaceC765020Tsv;
import Y.AObjectS288S0100000_18;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.feed.ui.HotSpotLabelAb;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.CreateEnableLimitImagePublishTextCount;
import com.ss.android.ugc.aweme.property.ImagePublishOptimizeUIExperiment;
import com.ss.android.ugc.aweme.property.PublishNewPreviewOptimizeExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.expand.ExpandMobUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.expand.TitleMobUtils;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagWordInput;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishFlashStickerHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.FloatManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.SaveSateScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherDmtEditText;
import com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.PublishModel;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS33S0001000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS8S0220000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class TitleEditorComponent extends UISlotComponent<C0TMB, TitleEditorScene, C759080TjL, C758790Tis> implements C0TMB, InterfaceC680210QfQ, InterfaceC1882870yzK, InterfaceC758930Tj6 {
    public static final /* synthetic */ KProperty<Object>[] N;
    public final Lazy A;
    public final Lazy B;
    public final Function0<TitleEditorScene> C;
    public final Function0<C759080TjL> D;
    public final Function0<C758790Tis> E;
    public final String F;
    public final C0TL3 G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final C692300Qyv<Boolean> f12611J;
    public final Lazy K;
    public final Lazy L;
    public boolean M;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC746870TBi f12612m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C761510TnG q;
    public final C0TF3 r;
    public final Pair<Integer, String> s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12613t;
    public boolean u;
    public boolean v;
    public final int w;
    public final C758810Tiu x;
    public final C758720Til y;
    public final Lazy z;

    @Override // X.C0TMB
    public final void Gl() {
        b1();
    }

    @Override // X.C0TMB
    public final boolean HF() {
        return this.H;
    }

    @Override // X.C0TMB
    public final C692300Qyv IG() {
        return this.f12611J;
    }

    @Override // X.C0TMB
    public final void PA() {
        d1();
    }

    @Override // X.C0TMB
    public final C0TL3 getConfigs() {
        return this.G;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C759080TjL> getDefaultStates() {
        return this.D;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.F;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C758790Tis> getSceneActions() {
        return this.E;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<TitleEditorScene> getSceneInstance() {
        return this.C;
    }

    @Override // X.C0TMB
    public final boolean jJ0() {
        return this.I;
    }

    @Override // X.C0TMB
    public final void r40() {
        c1();
    }

    @Override // X.C0TMB
    public final LiveState i01() {
        return get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent$isEditorExpandState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C759080TjL) obj).LJIILL);
            }
        });
    }

    @Override // X.C0TMB
    public final void AM0() {
        setState(AFLambdaS375S0000000_18.get$arr$(137));
    }

    @Override // X.C0TMB
    public final C759580Tk9 C21() {
        return (C759580Tk9) this.L.getValue();
    }

    public final C0T62 E0() {
        return (C0T62) this.b.getValue(this, N[0]);
    }

    @Override // X.C0TMB
    public final int EO() {
        return V0().LLJJJIL().getSelectionStart();
    }

    public final InterfaceC758860Tiz F0() {
        return (InterfaceC758860Tiz) this.d.getValue(this, N[2]);
    }

    @Override // X.C0TMB
    public final HashTagMentionEditText Gw0() {
        return V0().LLJJJIL();
    }

    public final InterfaceC748890TJc I0() {
        return (InterfaceC748890TJc) this.j.getValue(this, N[8]);
    }

    public final InterfaceC749380TKz N0() {
        return (InterfaceC749380TKz) this.f12613t.getValue();
    }

    @Override // X.C0TMB
    public final C759580Tk9 N40() {
        return (C759580Tk9) this.K.getValue();
    }

    public final C758940Tj7 O0() {
        return (C758940Tj7) this.n.getValue(this, N[12]);
    }

    public final InterfaceC758850Tiy P0() {
        return (InterfaceC758850Tiy) this.g.getValue(this, N[5]);
    }

    public final InterfaceC529360Kih T0() {
        return (InterfaceC529360Kih) this.k.getValue(this, N[9]);
    }

    public final InterfaceC747040TBz U0() {
        return (InterfaceC747040TBz) this.c.getValue(this, N[1]);
    }

    public final TitleEditorScene V0() {
        return (TitleEditorScene) this.z.getValue();
    }

    @Override // X.C0TMB
    public final int[] cB0() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(V0().LLJZIJLIL(), iArr);
        return iArr;
    }

    @Override // X.C0TMB
    public final void fz0() {
        setState(new ALambdaS902S0100000_18(this, 306));
    }

    @Override // X.C0TMB
    public final void k41() {
        V0().LLJJJIL().LJIIZILJ(true);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.q.LIZJ();
        O0().LIZJ(this);
    }

    @Override // X.C0TMB
    public final void tM() {
        setState(AFLambdaS375S0000000_18.get$arr$(136));
    }

    @Override // X.C0TMB
    public final void ws() {
        setState(new ALambdaS902S0100000_18(this, 305));
    }

    @Override // X.C0TMB
    public final boolean DM() {
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL = V0().LLJJJIL();
        if (hashTagMentionEditTextLLJJJIL.getLayout() == null || hashTagMentionEditTextLLJJJIL.getLayout().getHeight() <= hashTagMentionEditTextLLJJJIL.getHeight()) {
            return false;
        }
        return true;
    }

    @Override // X.C0TMB
    public final InputFilter[] KN0() {
        InputFilter[] filters = V0().LLJJJIL().getFilters();
        Intrinsics.checkNotNullExpressionValue(filters, "getFilters(...)");
        return filters;
    }

    public final void Oq0() {
        TimonTransmit.android_view_View_post(V0().LLJJJIL(), new Runnable() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent$refreshExpandButtonShow$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                boolean zBooleanValue;
                Boolean boolValueOf;
                C692300Qyv c692300QyvDJ0;
                Boolean bool;
                C692300Qyv c692300QyvRf0;
                Boolean bool2;
                InterfaceC747040TBz interfaceC747040TBzU0 = this.a.U0();
                boolean zBooleanValue2 = false;
                if (interfaceC747040TBzU0 != null && (c692300QyvRf0 = interfaceC747040TBzU0.rf0()) != null && (bool2 = (Boolean) c692300QyvRf0.getValue()) != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                InterfaceC758860Tiz interfaceC758860TizF0 = this.a.F0();
                if (interfaceC758860TizF0 != null && (c692300QyvDJ0 = interfaceC758860TizF0.DJ0()) != null && (bool = (Boolean) c692300QyvDJ0.getValue()) != null) {
                    zBooleanValue2 = bool.booleanValue();
                }
                if (C0T54.LJ(this.a.Q0()) && !((Boolean) this.a.i01().getValue()).booleanValue()) {
                    boolValueOf = Boolean.valueOf(this.a.DM());
                } else {
                    boolValueOf = null;
                }
                C0TF3 c0tf3 = this.a.r;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n                    refreshExpandButtonShow:\n                        isHashTagListShow=");
                sb.append(zBooleanValue);
                sb.append("\n                        isAtFriendListShow=");
                sb.append(zBooleanValue2);
                sb.append("\n                        isTextOverflow=");
                sb.append(boolValueOf);
                sb.append("\n                ");
                c0tf3.LIZJ(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
                TitleEditorComponent titleEditorComponent = this.a;
                titleEditorComponent.setState(new ALambdaS8S0220000_18(titleEditorComponent, zBooleanValue, zBooleanValue2, boolValueOf, 1));
                TitleEditorComponent titleEditorComponent2 = this.a;
                InterfaceC758870Tj0 interfaceC758870Tj0 = (InterfaceC758870Tj0) titleEditorComponent2.i.getValue(titleEditorComponent2, TitleEditorComponent.N[7]);
                if (interfaceC758870Tj0 != null) {
                    interfaceC758870Tj0.Oq0();
                }
            }
        });
    }

    public final PublishData Q0() {
        return ((PublishPageParams) this.o.getValue(this, N[13])).a;
    }

    @Override // X.C0TMB
    public final List<TextExtraStruct> St0() {
        List<TextExtraStruct> textExtraStructListWithHashTag = V0().LLJJJIL().getTextExtraStructListWithHashTag();
        if (textExtraStructListWithHashTag == null) {
            List<TextExtraStruct> listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
            return listEmptyList;
        }
        return textExtraStructListWithHashTag;
    }

    @Override // X.C0TMB
    public final Set<String> WM0() {
        Set<String> externalHashTagList = V0().LLJJJIL().getExternalHashTagList();
        Intrinsics.checkNotNullExpressionValue(externalHashTagList, "getExternalHashTagList(...)");
        return externalHashTagList;
    }

    @Override // X.C0TMB
    public final String ZC() {
        String string;
        Editable actualText = V0().LLJJJIL().getActualText();
        if (actualText == null || (string = actualText.toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // X.C0TMB
    public final String getContentText() {
        String string;
        Editable text = V0().LLJJJIL().getText();
        if (text == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // X.C0TMB
    public final String getTitleText() {
        String string;
        Editable text = V0().LLJJL().getText();
        if (text == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // X.C0TMB
    public final List<TextExtraStruct> nd1() {
        ArrayList<TextExtraStruct> starAtlasExtraList = V0().LLJJJIL().getStarAtlasExtraList();
        if (starAtlasExtraList == null) {
            List<TextExtraStruct> listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
            return listEmptyList;
        }
        return starAtlasExtraList;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        V0().LLJJL().addTextChangedListener(this.x);
        V0().LLJJJIL().addTextChangedListener(this.y);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        V0().LLJJL().removeTextChangedListener(this.x);
        V0().LLJJJIL().removeTextChangedListener(this.y);
    }

    @Override // X.C0TMB
    public final IMentionHintHelper st0() {
        return CommentServiceImpl.LLLL().LJLJJI(V0().LLJJJIL());
    }

    public final String u0() {
        if (!C0T54.LIZJ(Q0()) || ImagePublishOptimizeUIExperiment.LIZ()) {
            return null;
        }
        return C2274291DtI.LJ(this).getString(R.string.__res_0x7f112c7b);
    }

    @Override // X.C0TMB
    public final String wQ0() {
        String allHashTagNameAsString = V0().LLJJJIL().getAllHashTagNameAsString();
        Intrinsics.checkNotNullExpressionValue(allHashTagNameAsString, "getAllHashTagNameAsString(...)");
        return allHashTagNameAsString;
    }

    public final boolean X0() {
        if (C0T54.LJFF(Q0())) {
            if (Q0().getUseNewSlidesCover() || Q0().getBusinessType().LIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0TMB
    public final Pair<Integer, Integer> k91() {
        return new Pair<>(Integer.valueOf(V0().LLJZIJLIL().getWidth()), Integer.valueOf(V0().LLJZIJLIL().getHeight()));
    }

    @Override // X.C0TMB
    public final Pair<Integer, Integer> xT() {
        return new Pair<>(Integer.valueOf(V0().LLJJJIL().getSelectionStart()), Integer.valueOf(V0().LLJJJIL().getSelectionEnd()));
    }

    public final boolean A0() {
        if (!N0().Ny0()) {
            return false;
        }
        if (X0()) {
            return true;
        }
        if (!C0T54.LIZLLL(Q0()) && (C0T54.LJ(Q0()) || C0T54.LJFF(Q0()))) {
            return PublishVideoTitleExperiment.INSTANCE.isOpen();
        }
        return C0T54.LIZLLL(Q0());
    }

    @Override // X.C0TMB
    public final void NC() {
        int iIntValue;
        double dDoubleValue;
        DmtTextView dmtTextViewLLLIIIIL = V0().LLLIIIIL();
        Activity activityLJ = C2274291DtI.LJ(this);
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f0827ea);
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f0833fd;
        }
        Drawable drawable = ContextCompat.getDrawable(activityLJ, iIntValue);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            Double dValueOf = Double.valueOf(4.0d);
            if (dValueOf != null) {
                dDoubleValue = dValueOf.doubleValue();
            } else {
                dDoubleValue = 2.0d;
            }
            dmtTextViewLLLIIIIL.setCompoundDrawablePadding(C427150GiE.LIZ(dDoubleValue));
            dmtTextViewLLLIIIIL.setCompoundDrawables(drawable, null, null, null);
        }
    }

    public final boolean a1() {
        boolean z;
        boolean z2;
        Editable text;
        Editable text2;
        if (!N0().Ny0()) {
            return false;
        }
        TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL = V0().LLJJL();
        if (touchWatcherDmtEditTextLLJJL != null && (text2 = touchWatcherDmtEditTextLLJJL.getText()) != null && text2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL = V0().LLJJJIL();
        if (hashTagMentionEditTextLLJJJIL != null && (text = hashTagMentionEditTextLLJJJIL.getText()) != null && text.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            if (z2) {
                return true;
            }
        } else if (!z2) {
            return true;
        }
        return false;
    }

    @Override // X.C0TMB
    public final String aO0() {
        String strLJ;
        TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL = V0().LLJJL();
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL = V0().LLJJJIL();
        PublishData publishDataQ0 = Q0();
        C0T4E businessType = publishDataQ0.getBusinessType();
        String string = null;
        if (businessType instanceof C0T52) {
            publishDataQ0.getBusinessType().getClass();
            Pattern pattern = C0TJP.LIZ;
            String strLIZJ = C758960Tj9.LIZJ(touchWatcherDmtEditTextLLJJL);
            Editable actualText = hashTagMentionEditTextLLJJJIL.getActualText();
            if (actualText != null) {
                string = actualText.toString();
            }
            strLJ = C0TJP.LJ(strLIZJ, string);
        } else {
            if (businessType instanceof C0T4G) {
                publishDataQ0.getBusinessType().getClass();
                Editable actualText2 = hashTagMentionEditTextLLJJJIL.getActualText();
                if (actualText2 != null) {
                    strLJ = actualText2.toString();
                }
                return "";
            }
            if (businessType instanceof C0T53) {
                publishDataQ0.getBusinessType().getClass();
                Pattern pattern2 = C0TJP.LIZ;
                String strLIZJ2 = C758960Tj9.LIZJ(touchWatcherDmtEditTextLLJJL);
                Editable actualText3 = hashTagMentionEditTextLLJJJIL.getActualText();
                if (actualText3 != null) {
                    string = actualText3.toString();
                }
                strLJ = C0TJP.LJ(strLIZJ2, string);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (strLJ == null) {
            return "";
        }
        return strLJ;
    }

    public final boolean t0() {
        CreationData creationData;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        List<InfiniClipOriginalData> originDataList;
        if (!C0T54.LJ(Q0())) {
            return false;
        }
        PublishVideoTitleExperiment publishVideoTitleExperiment = PublishVideoTitleExperiment.INSTANCE;
        if (!publishVideoTitleExperiment.isEnterAlwaysShow()) {
            if (!publishVideoTitleExperiment.isEnterShowOnlyDurationMore1Min()) {
                return false;
            }
            PublishData publishDataQ0 = Q0();
            if (!(publishDataQ0 instanceof CreationDataPublishData)) {
                return false;
            }
            CreationDataPublishData creationDataPublishData = (CreationDataPublishData) publishDataQ0;
            long playDuration = 0;
            if (creationDataPublishData == null || (creationData = creationDataPublishData.getCreationData()) == null || (editorData = creationData.getEditorData()) == null || (packData = editorData.getPackData()) == null) {
                return false;
            }
            for (InfiniPackData infiniPackData : packData) {
                if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null) {
                    Iterator<T> it = originDataList.iterator();
                    while (it.hasNext()) {
                        playDuration += ((InfiniClipOriginalData) it.next()).getPlayDuration();
                    }
                }
            }
            if (playDuration < 60000) {
                return false;
            }
        }
        return true;
    }

    public final C759150TjS x0() {
        if (HotSpotLabelAb.LIZ()) {
            String hotSpotSentence = Q0().getHotSpotData().getHotSpotSentence();
            String sentenceId = Q0().getHotSpotData().getSentenceId();
            boolean z = true;
            if (hotSpotSentence != null && hotSpotSentence.length() > 0 && sentenceId != null && sentenceId.length() > 0) {
                if (!C0T54.LIZLLL(Q0()) && !C0T54.LJFF(Q0())) {
                    z = false;
                }
                return new C759150TjS(hotSpotSentence, sentenceId, z);
            }
            return null;
        }
        return null;
    }

    public final int z0() {
        boolean z;
        float f;
        DisplayMetrics displayMetrics;
        InterfaceC748890TJc interfaceC748890TJcI0 = I0();
        if (interfaceC748890TJcI0 != null && interfaceC748890TJcI0.wh1()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (C0T54.LIZLLL(Q0()) || Q0().getUseNewSlidesCover())) {
            if (PublishNewPreviewOptimizeExperiment.LIZ()) {
                f = 48;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = (float) 56.0d;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        }
        if (!C0T54.LIZJ(Q0())) {
            return 0;
        }
        return UIUtils.INSTANCE.dp2px(C2274291DtI.LJ(this), 56.0d);
    }

    public final void B0() {
        int i;
        View viewFindViewById = C2274291DtI.LJ(this).findViewById(R.id.i8j);
        int iW0 = W0(C2274291DtI.LJ(this).findViewById(R.id.t_p));
        int iW02 = W0(C2274291DtI.LJ(this).findViewById(R.id.t7__res_0x7f0a8477));
        int iW03 = W0(C2274291DtI.LJ(this).findViewById(R.id.t7__res_0x7f0a8478));
        View viewFindViewById2 = C2274291DtI.LJ(this).findViewById(R.id.i6u);
        if (viewFindViewById2 != null && viewFindViewById2.getVisibility() == 0) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewById2, iArr);
            i = iArr[1];
        } else {
            i = 0;
        }
        int i2 = this.w - (O0().LIZJ + 60);
        if (i > 0) {
            if (iW03 > 0 && i2 - iW03 >= 0) {
                s0(iW03, i, viewFindViewById2.getHeight(), viewFindViewById);
                TitleMobUtils.LIZJ(Q0().getCreationId(), true, true);
                return;
            } else if (iW02 > 0 && i2 - iW02 >= 0) {
                s0(iW02, i, viewFindViewById2.getHeight(), viewFindViewById);
                TitleMobUtils.LIZJ(Q0().getCreationId(), true, false);
                return;
            } else if (iW0 > 0 && i2 - iW0 >= 0) {
                s0(iW0, i, viewFindViewById2.getHeight(), viewFindViewById);
                TitleMobUtils.LIZJ(Q0().getCreationId(), false, false);
                return;
            }
        }
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.height = this.w + viewFindViewById2.getHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        }
        TitleMobUtils.LIZJ(Q0().getCreationId(), false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Z0() {
        /*
            r6 = this;
            X.0TKz r0 = r6.N0()
            boolean r0 = r0.Ny0()
            r5 = 0
            if (r0 != 0) goto Lc
            return r5
        Lc:
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r6.Q0()
            X.0T4E r0 = r0.getBusinessType()
            boolean r0 = r0.LIZIZ
            if (r0 != 0) goto L82
            X.0QfK r2 = r6.o
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent.N
            r0 = 13
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r6, r0)
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams r0 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams) r0
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r1 = r0.a
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData
            if (r0 != 0) goto L93
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData r1 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData) r1
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r1.getCreationData()
            int r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.K0(r0)
            long r3 = (long) r0
            r1 = 180000(0x2bf20, double:8.8932E-319)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L82
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.settings.TitleEditorExposeSettings.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L82
            r2 = 1
        L51:
            com.ss.aweme.paas.CallScope r1 = new com.ss.aweme.paas.CallScope
            r1.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r1.getHasMatched()
            if (r0 != 0) goto L84
            r1.getCallResult()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.settings.TitleEditorExposeSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L80
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.settings.TitleEditorExposeSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L80
            if (r2 == 0) goto L81
        L80:
            r5 = 1
        L81:
            return r5
        L82:
            r2 = 0
            goto L51
        L84:
            r1.getCallResult()
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L8d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L93:
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData r1 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData) r1
            r1.getEditModel()
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException r0 = new com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent.Z0():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d1() {
        InterfaceC748890TJc interfaceC748890TJcI0 = I0();
        if (interfaceC748890TJcI0 != null && interfaceC748890TJcI0.wh1() && PublishNewPreviewOptimizeExperiment.LIZ()) {
            int i = C758740Tin.LIZ[((TitleEditorState) get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent$onToggleEditorExpandStatesClick$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C759080TjL) obj).LJJIII;
                }
            }).getValue()).ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i != 4 && i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                setState(AFLambdaS375S0000000_18.get$arr$(128));
                PublishMobHelper.LJIIZILJ(Q0());
                ExpandMobUtilsKt.LIZ(Q0(), false);
                return;
            }
            if (O0().LIZIZ()) {
                setState(AFLambdaS375S0000000_18.get$arr$(NitaOptAB.OPEN_ALL));
            } else {
                this.u = true;
                setState(new ALambdaS902S0100000_18(this, 303));
            }
            PublishMobHelper.LJIJ(Q0());
            ExpandMobUtilsKt.LIZ(Q0(), true);
            return;
        }
        if (((Boolean) i01().getValue()).booleanValue()) {
            if (O0().LIZIZ()) {
                setState(AFLambdaS375S0000000_18.get$arr$(129));
            } else {
                setState(AFLambdaS375S0000000_18.get$arr$(130));
            }
            PublishMobHelper.LJIIZILJ(Q0());
            ExpandMobUtilsKt.LIZ(Q0(), false);
            return;
        }
        if (O0().LIZIZ()) {
            setState(AFLambdaS375S0000000_18.get$arr$(131));
        } else {
            this.u = true;
            setState(new ALambdaS902S0100000_18(this, 304));
        }
        PublishMobHelper.LJIJ(Q0());
        ExpandMobUtilsKt.LIZ(Q0(), true);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        PublishComposer publish;
        C692300Qyv c692300QyvDJ0;
        C692300Qyv c692300QyvRf0;
        super.onCreate();
        PublishFlashStickerHelper.LIZ.getClass();
        PublishFlashStickerHelper.LIZIZ = null;
        PublishFlashStickerHelper.LIZJ = false;
        O0().LIZ(this);
        this.q.LIZIZ(new TitleEditorComponent$initEventWatchers$1(this));
        ((LoginManager) this.p.getValue(this, N[15])).LIZJ(new C0TD6() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent$initEventWatchers$2
            @Override // X.C0TD6
            public final void onLogin() {
                this.LIZ.setState(AFLambdaS375S0000000_18.get$arr$(116));
            }
        });
        i01().observe(this, new AObjectS288S0100000_18(this, 16));
        ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 297);
        InterfaceC747040TBz interfaceC747040TBzU0 = U0();
        if (interfaceC747040TBzU0 != null && (c692300QyvRf0 = interfaceC747040TBzU0.rf0()) != null) {
            c692300QyvRf0.observe(this, new AObjectS288S0100000_18((Function1) aLambdaS902S0100000_18, 15));
        }
        InterfaceC758860Tiz interfaceC758860TizF0 = F0();
        if (interfaceC758860TizF0 != null && (c692300QyvDJ0 = interfaceC758860TizF0.DJ0()) != null) {
            c692300QyvDJ0.observe(this, new AObjectS288S0100000_18((Function1) aLambdaS902S0100000_18, 15));
        }
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new TitleEditorComponent$initEventWatchers$4(this, null));
        whenReady(this, InterfaceC746870TBi.class, new ALambdaS902S0100000_18(this, 296));
        InterfaceC748890TJc interfaceC748890TJcI0 = I0();
        if (interfaceC748890TJcI0 != null && interfaceC748890TJcI0.wh1() && PublishNewPreviewOptimizeExperiment.LIZ()) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent$observeEditorState$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C759080TjL) obj).LJJIII;
                }
            }).observe(this, Lifecycle.State.STARTED, new ALambdaS491S0200000_18(booleanRef, this, 83));
        }
        Creation composerData = Q0().getComposerData();
        if (composerData != null && (publish = composerData.getPublish()) != null) {
            PublishData publishData = Q0();
            ALambdaS955S0100000_18 aLambdaS955S0100000_18 = new ALambdaS955S0100000_18(this, 14);
            Intrinsics.checkNotNullParameter(publishData, "publishData");
            if (publishData instanceof EditModelPublishData) {
                ComposerExt.LIZIZ(publish, ((EditModelPublishData) publishData).getEditModel(), aLambdaS955S0100000_18);
            } else {
                if (publishData instanceof CreationDataPublishData) {
                    ComposerExt.LIZ(publish, ((CreationDataPublishData) publishData).getCreationData(), aLambdaS955S0100000_18);
                    return;
                }
                throw new IllegalStateException();
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TitleEditorComponent.class, "actionBarApi", "getActionBarApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/actionbar/ActionBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TitleEditorComponent.class, "recommendHashTagApi", "getRecommendHashTagApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/recommendhashtag/RecommendHashTagApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TitleEditorComponent.class, "atFriendApi", "getAtFriendApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/atfriend/AtFriendApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TitleEditorComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TitleEditorComponent.class, "otherLogicApi", "getOtherLogicApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/otherlogic/OtherLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(TitleEditorComponent.class, "publishContainerComponentApi", "getPublishContainerComponentApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/publishcontainer/PublishContainerComponentApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(TitleEditorComponent.class, "horizontalHashTagApi", "getHorizontalHashTagApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/horizontalhashtag/HorizontalHashTagApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(TitleEditorComponent.class, "titleEditorExtraApi", "getTitleEditorExtraApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditorextra/TitleEditorExtraApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(TitleEditorComponent.class, "baseCoverApi", "getBaseCoverApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/cover/BaseCoverApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(TitleEditorComponent.class, "publishTitleTemplateApi", "getPublishTitleTemplateApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titletemplate/PublishTitleTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(TitleEditorComponent.class, "publishPageStateApi", "getPublishPageStateApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/pagestate/PublishPageStateApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(TitleEditorComponent.class, "floatManager", "getFloatManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/floatmanager/FloatManager;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(TitleEditorComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(TitleEditorComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(TitleEditorComponent.class, "saveStateManager", "getSaveStateManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/SaveStateManager;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(TitleEditorComponent.class, "loginManager", "getLoginManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/LoginManager;", 0);
        Reflection.property1(propertyReference1Impl16);
        N = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16};
    }

    public final void b1() {
        boolean z;
        if (this.f12611J.getValue().booleanValue() && O0().LIZIZ()) {
            CreativeStyleToastFactory.LIZLLL(C2274291DtI.LJ(this), C2274291DtI.LJ(this).getString(R.string.__res_0x7f112c1e), CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL = V0().LLJJJIL();
        if (hashTagMentionEditTextLLJJJIL.getSelectionStart() < hashTagMentionEditTextLLJJJIL.getSelectionEnd()) {
            return;
        }
        if (HashTagCountLimitLevelExperiment.LIZJ()) {
            HashTagCountLimitLevelExperiment.LJFF(hashTagMentionEditTextLLJJJIL.getContext(), Q0().getMobData().getEditReportModel(), Q0().getCreationId());
            return;
        }
        Editable text = hashTagMentionEditTextLLJJJIL.getText();
        if (text == null) {
            return;
        }
        String creationId = Q0().getCreationId();
        EditReportModel editReportModel = Q0().getMobData().getEditReportModel();
        if (text.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        TitleMobUtils.LIZ(editReportModel, creationId, z);
        if (text.length() >= this.s.getFirst().intValue()) {
            Activity activityLJ = C2274291DtI.LJ(this);
            String second = this.s.getSecond();
            if (second.length() == 0) {
                second = C2274291DtI.LJ(this).getString(R.string.__res_0x7f117ac2, this.s.getFirst());
                Intrinsics.checkNotNullExpressionValue(second, "getString(...)");
            }
            CreativeStyleToastFactory.LIZLLL(activityLJ, second, CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        String string = text.toString();
        if (!StringsKt__StringsJVMKt.endsWith$default(string, "#", false, 2, null)) {
            AbstractC770040U2l abstractC770040U2l = (AbstractC770040U2l) this.B.getValue();
            abstractC770040U2l.getClass();
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            abstractC770040U2l.c = string;
        }
        ((HashTagMobHelper) this.A.getValue()).gl1("click_tag_button");
        int selectionStart = Selection.getSelectionStart(text);
        if (selectionStart == -1) {
            return;
        }
        text.insert(selectionStart, "#");
        InterfaceC748890TJc interfaceC748890TJcI0 = I0();
        if (interfaceC748890TJcI0 != null && interfaceC748890TJcI0.wh1()) {
            if (!((Boolean) HashTagWordInput.LIZ.getValue()).booleanValue()) {
                setState(new ALambdaS902S0100000_18(this, 298));
                return;
            }
        } else {
            C0TEC.LIZ(Q0());
        }
        setState(AFLambdaS375S0000000_18.get$arr$(117));
    }

    public final void c1() {
        boolean zIsLogin;
        boolean z;
        int i;
        InterfaceC497690JWy accountService;
        if (this.f12611J.getValue().booleanValue() && O0().LIZIZ()) {
            CreativeStyleToastFactory.LIZLLL(C2274291DtI.LJ(this), C2274291DtI.LJ(this).getString(R.string.__res_0x7f112c1f), CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL = V0().LLJJJIL();
        if (hashTagMentionEditTextLLJJJIL.getSelectionStart() < hashTagMentionEditTextLLJJJIL.getSelectionEnd()) {
            return;
        }
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            String string = C2274291DtI.LJ(this).getString(R.string.__res_0x7f116b69);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Activity activityLJ = C2274291DtI.LJ(this);
            C430840GoB c430840GoBLIZ = C0TD5.LIZ(string);
            Intrinsics.checkNotNull(c430840GoBLIZ);
            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(activityLJ, "", "click_at_friend", c430840GoBLIZ.LIZ));
            return;
        }
        Editable text = hashTagMentionEditTextLLJJJIL.getText();
        if (text == null) {
            return;
        }
        String creationId = Q0().getCreationId();
        EditReportModel editReportModel = Q0().getMobData().getEditReportModel();
        if (text.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        TitleMobUtils.LIZIZ(editReportModel, creationId, z);
        if (text.length() >= this.s.getFirst().intValue()) {
            if (A0() && (C0T54.LIZLLL(Q0()) || X0())) {
                if (CreateEnableLimitImagePublishTextCount.LIZ()) {
                    i = R.string.__res_0x7f117ac3;
                } else {
                    i = R.string.__res_0x7f11639a;
                }
            } else {
                i = R.string.__res_0x7f112c24;
            }
            Activity activityLJ2 = C2274291DtI.LJ(this);
            String second = this.s.getSecond();
            if (second.length() == 0) {
                second = C2274291DtI.LJ(this).getString(i, this.s.getFirst());
                Intrinsics.checkNotNullExpressionValue(second, "getString(...)");
            }
            CreativeStyleToastFactory.LIZLLL(activityLJ2, second, CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        AbstractC770040U2l abstractC770040U2l = (AbstractC770040U2l) this.B.getValue();
        String string2 = text.toString();
        abstractC770040U2l.getClass();
        Intrinsics.checkNotNullParameter(string2, "<set-?>");
        abstractC770040U2l.c = string2;
        int selectionStart = Selection.getSelectionStart(text);
        if (selectionStart == -1) {
            return;
        }
        text.insert(selectionStart, "@");
        InterfaceC748890TJc interfaceC748890TJcI0 = I0();
        if (interfaceC748890TJcI0 != null && interfaceC748890TJcI0.wh1()) {
            if (N0().gH0()) {
                setState(new ALambdaS902S0100000_18(this, 299));
                return;
            }
        } else {
            C0TEC.LIZ(Q0());
        }
        setState(AFLambdaS375S0000000_18.get$arr$(118));
    }

    @Override // X.C0TMB
    public final void GX0(AbstractC759000TjD ctrlKeyboardEventData) {
        Intrinsics.checkNotNullParameter(ctrlKeyboardEventData, "ctrlKeyboardEventData");
        setState(new ALambdaS902S0100000_18(ctrlKeyboardEventData, 293));
    }

    @Override // X.C0TMB
    public final void P51(int i) {
        setState(new ALambdaS33S0001000_18(i, 1));
    }

    @Override // X.C0TMB
    public final void TF(C759010TjE ctrlKeyboardEventData) {
        Intrinsics.checkNotNullParameter(ctrlKeyboardEventData, "ctrlKeyboardEventData");
        GX0(ctrlKeyboardEventData);
    }

    @Override // X.C0TMB
    public final void l31(int i) {
        setState(new ALambdaS33S0001000_18(i, 2));
    }

    public static int W0(View view) {
        if (view != null && view.getVisibility() == 0) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            return iArr[1] + view.getHeight();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC758930Tj6
    public final void LJIIJJI(int i) {
        if (((Boolean) i01().getValue()).booleanValue()) {
            setState(AFLambdaS375S0000000_18.get$arr$(BuildConfig.VERSION_CODE));
        }
    }

    @Override // X.C0TMB
    public final void mj1(C0U2X callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        V0().LLJJJIL().setOnGetTextCallback(callback);
    }

    @Override // X.C0TMB
    public final void mr0(C0U2Q callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        V0().LLJJJIL().setMentionHintSelectCallback(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC758950Tj8
    public final void LJII(int i) {
        if (this.v) {
            return;
        }
        this.v = true;
        if (((Boolean) i01().getValue()).booleanValue()) {
            setState(AFLambdaS375S0000000_18.get$arr$(119));
        }
        setState(AFLambdaS375S0000000_18.get$arr$(120));
    }

    @Override // X.InterfaceC758950Tj8
    public final void onKeyboardShow(int i) {
        InterfaceC748890TJc interfaceC748890TJcI0;
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleEditorScene onKeyboardShow shouldExpandEditorAfterKeyboardShow = ");
        sb.append(this.u);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        this.v = false;
        if (!ArraysKt___ArraysKt.contains(new TitleEditorState[]{TitleEditorState.FLOAT_SMALL, TitleEditorState.EXPAND, TitleEditorState.EXPAND_SMALL}, getState().LJJIII)) {
            setState(new ALambdaS902S0100000_18(this, 300));
        }
        if (this.u || ((interfaceC748890TJcI0 = I0()) != null && interfaceC748890TJcI0.wh1())) {
            this.u = false;
            setState(AFLambdaS375S0000000_18.get$arr$(122));
        } else {
            C0TEC.LIZ(Q0());
        }
        setState(AFLambdaS375S0000000_18.get$arr$(123));
    }

    @Override // X.C0TMB
    public final void pk0(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL = V0().LLJJJIL();
        Editable text = hashTagMentionEditTextLLJJJIL.getText();
        if (text != null) {
            int selectionStart = hashTagMentionEditTextLLJJJIL.getSelectionStart();
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) text, "@", 0, false, 6, (Object) null);
            if (iLastIndexOf$default >= 0 && iLastIndexOf$default < selectionStart) {
                text.delete(iLastIndexOf$default, selectionStart);
            }
        }
        C763450TqO.LIZ(hashTagMentionEditTextLLJJJIL, new C763460TqP(0, user.getNickname(), user.getUid(), user.getSecUid(), user.getFollowStatus()));
        hashTagMentionEditTextLLJJJIL.LJIIL();
    }

    public final void D0(boolean z) {
        String string;
        CreationDataPublishData creationDataPublishData;
        CreationData creationData;
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL = V0().LLJJJIL();
        try {
            if (!ImagePublishOptimizeUIExperiment.LIZ() || !getState().LJJIJIIJI) {
                if (CreateEnableLimitImagePublishTextCount.LIZ()) {
                    PublishData publishDataQ0 = Q0();
                    if ((publishDataQ0 instanceof CreationDataPublishData) && (creationDataPublishData = (CreationDataPublishData) publishDataQ0) != null && (creationData = creationDataPublishData.getCreationData()) != null && CreationReviewerExtKt.H0(creationData)) {
                        return;
                    }
                }
                if (!getState().LJIJJ) {
                    if (hashTagMentionEditTextLLJJJIL.getLineCount() >= 200) {
                        if (z) {
                            CreativeStyleToastFactory.LJ(C2274291DtI.LJ(this), R.string.__res_0x7f118b06, CreativeStyleToastFactory.ToastScene.PUBLISH);
                        }
                        Editable text = hashTagMentionEditTextLLJJJIL.getText();
                        if (text != null && (string = text.toString()) != null) {
                            hashTagMentionEditTextLLJJJIL.setText(string.subSequence(0, string.length() - 1));
                            hashTagMentionEditTextLLJJJIL.setSelection(string.length());
                        } else {
                            return;
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.com7.tit3.tit4", "chcon2inplin2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C0TMB
    public final void qC0(int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        DmtTextView dmtTextViewLLLIIIIL = V0().LLLIIIIL();
        dmtTextViewLLLIIIIL.setCompoundDrawablePadding(i);
        dmtTextViewLLLIIIIL.setCompoundDrawables(drawable, null, null, null);
    }

    @Override // X.C0TMB
    public final void xx(PublishModel publishModel, Function2<? super DmtEditText, ? super HashTagMentionEditText, Unit> function2) {
        String string;
        Object next;
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL = V0().LLJJL();
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL = V0().LLJJJIL();
        if (function2 != null) {
            function2.invoke(touchWatcherDmtEditTextLLJJL, hashTagMentionEditTextLLJJJIL);
        }
        publishModel.setTitle(C758960Tj9.LIZJ(touchWatcherDmtEditTextLLJJL));
        Editable actualText = hashTagMentionEditTextLLJJJIL.getActualText();
        if (actualText != null) {
            string = actualText.toString();
        } else {
            string = null;
        }
        publishModel.setText(string);
        List<TextExtraStruct> textExtraStructListWithHashTag = hashTagMentionEditTextLLJJJIL.getTextExtraStructListWithHashTag();
        if (textExtraStructListWithHashTag == null) {
            textExtraStructListWithHashTag = new ArrayList<>();
        }
        if (!publishModel.getTextExtra().isEmpty()) {
            List<TextExtraStruct> textExtra = publishModel.getTextExtra();
            for (TextExtraStruct textExtraStruct : textExtraStructListWithHashTag) {
                Iterator<T> it = textExtra.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        TextExtraStruct textExtraStruct2 = (TextExtraStruct) next;
                        if (textExtraStruct.getStart() == textExtraStruct2.getStart() && textExtraStruct.getEnd() == textExtraStruct2.getEnd() && textExtraStruct2.getType() == textExtraStruct.getType()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                TextExtraStruct textExtraStruct3 = (TextExtraStruct) next;
                if (textExtraStruct3 != null && textExtraStruct3.getSubtype() != 0) {
                    textExtraStruct.setSubType(textExtraStruct3.getSubtype());
                }
            }
        }
        publishModel.setTextExtra(textExtraStructListWithHashTag);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v49, types: [X.0Tiu] */
    /* JADX WARN: Type inference failed for: r0v50, types: [X.0Til] */
    public TitleEditorComponent(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0T62.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC747040TBz.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC758860Tiz.class);
        this.e = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC746230T8w.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC758850Tiy.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC747680TEl.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC758870Tj0.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC748890TJc.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC529360Kih.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC747030TBy.class);
        C680170QfM.LIZ(diContainer, FloatManager.class);
        this.n = C680170QfM.LIZ(diContainer, C758940Tj7.class);
        this.o = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, C761500TnF.class);
        this.p = C680170QfM.LIZ(diContainer, LoginManager.class);
        this.q = ((C761500TnF) c680150QfKLIZ.getValue(this, N[14])).LIZ(SaveSateScene.TITLE_EDITOR);
        this.r = new C0TF3("TitleEditorComponent");
        this.s = C746350T9i.LIZ(!C0T54.LJ(Q0()));
        this.f12613t = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 218));
        UIUtils.dip2Px(53.0f);
        C706770RhA.LJI(C2268221DjV.LIZIZ());
        C706770RhA.LJIILIIL(C2268221DjV.LIZIZ());
        C706770RhA.LJIIIZ(C2268221DjV.LIZIZ());
        this.w = C706770RhA.LJI(C2268221DjV.LIZIZ());
        this.x = new TextWatcher() { // from class: X.0Tiu
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                TitleEditorComponent titleEditorComponent = this.a;
                titleEditorComponent.H = true;
                titleEditorComponent.getClass();
                titleEditorComponent.setState(AFLambdaS375S0000000_18.get$arr$(115));
            }
        };
        this.y = new TextWatcher() { // from class: X.0Til
            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                C692300Qyv c692300QyvDJ0;
                C692300Qyv c692300QyvRf0;
                TitleEditorComponent titleEditorComponent = this.a;
                titleEditorComponent.I = true;
                InterfaceC746230T8w interfaceC746230T8w = (InterfaceC746230T8w) titleEditorComponent.f.getValue(titleEditorComponent, TitleEditorComponent.N[4]);
                if (interfaceC746230T8w != null) {
                    interfaceC746230T8w.Jo();
                }
                InterfaceC747040TBz interfaceC747040TBzU0 = this.a.U0();
                if (interfaceC747040TBzU0 == null || (c692300QyvRf0 = interfaceC747040TBzU0.rf0()) == null || !Intrinsics.areEqual(c692300QyvRf0.getValue(), Boolean.TRUE)) {
                    InterfaceC758860Tiz interfaceC758860TizF0 = this.a.F0();
                    if (interfaceC758860TizF0 != null && (c692300QyvDJ0 = interfaceC758860TizF0.DJ0()) != null && Intrinsics.areEqual(c692300QyvDJ0.getValue(), Boolean.TRUE)) {
                        return;
                    }
                    this.a.D0(false);
                    this.a.Oq0();
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                HashTagMentionEditText hashTagMentionEditTextLLJJJIL;
                ArrayList<TextExtraStruct> starAtlasExtraList;
                Editable text;
                if (i3 > 0 || (starAtlasExtraList = (hashTagMentionEditTextLLJJJIL = this.a.V0().LLJJJIL()).getStarAtlasExtraList()) == null) {
                    return;
                }
                Iterator<TextExtraStruct> it = starAtlasExtraList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    TextExtraStruct next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (i == next.getEnd() && (text = hashTagMentionEditTextLLJJJIL.getText()) != null) {
                        text.insert(i, " ");
                    }
                }
            }
        };
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 222));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 221));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 226));
        this.C = new ALambdaS849S0100000_18(this, 224);
        this.D = new ALambdaS849S0100000_18(this, 220);
        this.E = new ALambdaS849S0100000_18(this, 223);
        this.F = "TitleEditorComponent";
        this.G = new C0TL3(this);
        this.f12611J = new C692300Qyv<>(Boolean.FALSE);
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 225));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 219));
        this.M = true;
    }

    @Override // X.C0TMB
    public final void Lf0(AVChallenge challenge, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL = V0().LLJJJIL();
        int selectionStart = hashTagMentionEditTextLLJJJIL.getSelectionStart();
        if (selectionStart == -1) {
            return;
        }
        String strSubstring = String.valueOf(hashTagMentionEditTextLLJJJIL.getText()).substring(0, selectionStart);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (z) {
            if (C763440TqN.LIZ(strSubstring) || StringsKt__StringsJVMKt.endsWith$default(strSubstring, "#", false, 2, null)) {
                C757540Tgr c757540TgrLIZ = C0TYL.LIZ(strSubstring, challenge.getChallengeName());
                Editable text = hashTagMentionEditTextLLJJJIL.getText();
                if (text != null) {
                    text.replace(StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring, "#", 0, false, 6, (Object) null), selectionStart, c757540TgrLIZ.LIZJ);
                }
                String tagStr = c757540TgrLIZ.LIZJ;
                Intrinsics.checkNotNullExpressionValue(tagStr, "tagStr");
                hashTagMentionEditTextLLJJJIL.LIZJ(challenge, StringsKt__StringsKt.trim((CharSequence) tagStr).toString());
                hashTagMentionEditTextLLJJJIL.LJIIZILJ(true);
                if (z2) {
                    setState(AFLambdaS375S0000000_18.get$arr$(113));
                }
            }
        } else {
            C757540Tgr c757540TgrLIZ2 = C0TYL.LIZ(strSubstring, challenge.getChallengeName());
            Editable text2 = hashTagMentionEditTextLLJJJIL.getText();
            if (text2 != null) {
                text2.replace(selectionStart, selectionStart, c757540TgrLIZ2.LIZJ);
            }
            String tagStr2 = c757540TgrLIZ2.LIZJ;
            Intrinsics.checkNotNullExpressionValue(tagStr2, "tagStr");
            hashTagMentionEditTextLLJJJIL.LIZJ(challenge, StringsKt__StringsKt.trim((CharSequence) tagStr2).toString());
            hashTagMentionEditTextLLJJJIL.LJIIZILJ(true);
            if (z2) {
                setState(AFLambdaS375S0000000_18.get$arr$(114));
            }
        }
        C755570Tdg.LIZ(challenge, true);
    }

    public final void s0(int i, int i2, int i3, View view) {
        int i4 = i - i2;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = (this.w + i3) - i4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
