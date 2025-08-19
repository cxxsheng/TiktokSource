package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.C1065250dia;
import X.C1363400lTT;
import X.C1373670lk2;
import X.C1883040yzb;
import X.C1897830zNS;
import X.C678260QcH;
import X.InterfaceC1363420lTV;
import Y.ACListenerS17S0300000_16;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.ss.ugc.aweme.creative.ChapterPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class ChapterDetailEditScene extends UIScene<C1897830zNS, C678260QcH> {
    public EditText a;
    public EditText b;
    public EditText c;
    public TextView d;
    public TextView e;
    public View f;
    public TextView g;
    public ImageView h;
    public ViewGroup i;
    public LinearLayout j;
    public DuxButton k;
    public ChapterDetail l;

    public final boolean LLJJJ(int i) {
        if (128 > i) {
            return false;
        }
        if (i >= 688) {
            if (768 > i) {
                return false;
            }
            if (i >= 1024) {
                if (1536 > i) {
                    return false;
                }
                if (i >= 1792) {
                    if (3072 > i) {
                        return false;
                    }
                    if (i >= 3200) {
                        if (7616 > i) {
                            return false;
                        }
                        if (i >= 7680 && i >= 7936) {
                            if (8192 > i) {
                                return false;
                            }
                            if (i >= 8352) {
                                if (8400 > i) {
                                    return false;
                                }
                                if (i >= 8528) {
                                    if (8592 > i) {
                                        return false;
                                    }
                                    if (i >= 9216) {
                                        if (9312 > i) {
                                            return false;
                                        }
                                        if (i >= 9728 && i >= 10224) {
                                            if (10496 > i) {
                                                return false;
                                            }
                                            if (i >= 10752) {
                                                if (11008 > i) {
                                                    return false;
                                                }
                                                if (i >= 11264) {
                                                    if (11360 > i) {
                                                        return false;
                                                    }
                                                    if (i >= 11392) {
                                                        if (11776 > i) {
                                                            return false;
                                                        }
                                                        if (i >= 11904) {
                                                            if (42128 > i) {
                                                                return false;
                                                            }
                                                            if (i >= 42192) {
                                                                if (57344 > i) {
                                                                    return false;
                                                                }
                                                                if (i >= 63744) {
                                                                    if (65024 > i) {
                                                                        return false;
                                                                    }
                                                                    if (i >= 65040) {
                                                                        if (65072 > i) {
                                                                            return false;
                                                                        }
                                                                        if (i >= 65104) {
                                                                            if (126976 > i) {
                                                                                return false;
                                                                            }
                                                                            if (i >= 127024) {
                                                                                if (127136 > i) {
                                                                                    return false;
                                                                                }
                                                                                if (i >= 127232 && i >= 128592) {
                                                                                    if (128640 > i) {
                                                                                        return false;
                                                                                    }
                                                                                    if (i >= 128768) {
                                                                                        if (129296 > i) {
                                                                                            return false;
                                                                                        }
                                                                                        if (i >= 129388 && (129408 > i || i >= 129505)) {
                                                                                            return false;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EditType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EditType[] $VALUES;
        public static final EditType CHAPTER_ABSTRACT;
        public static final EditType CHAPTER_DETAIL;

        public static EnumEntries<EditType> getEntries() {
            return $ENTRIES;
        }

        public static EditType[] values() {
            return (EditType[]) $VALUES.clone();
        }

        static {
            EditType editType = new EditType("CHAPTER_DETAIL", 0);
            CHAPTER_DETAIL = editType;
            EditType editType2 = new EditType("CHAPTER_ABSTRACT", 1);
            CHAPTER_ABSTRACT = editType2;
            EditType[] editTypeArr = {editType, editType2};
            $VALUES = editTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(editTypeArr);
        }

        public static EditType valueOf(String str) {
            return (EditType) Enum.valueOf(EditType.class, str);
        }

        public EditType(String str, int i) {
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        getView().clearFocus();
    }

    public final void LLJJJIL(List<? extends ChapterPoint> list) {
        float f;
        DisplayMetrics displayMetrics;
        if (list.size() <= 1) {
            f = 250;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 300;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0zNV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams;
                    ViewGroup viewGroup2 = this.a.i;
                    if (viewGroup2 != null) {
                        layoutParams = viewGroup2.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = iRoundToInt;
                        }
                    } else {
                        layoutParams = null;
                    }
                    ViewGroup viewGroup3 = this.a.i;
                    if (viewGroup3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams);
                    }
                }
            });
        }
    }

    public final View LLJJIJIIJIL(List<? extends ChapterPoint> list) {
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d0183, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m70);
        C1065250dia.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS17S0300000_16(this, list, viewInflate, 15));
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.addView(viewInflate);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0RQ1, android.view.Window, androidx.lifecycle.Lifecycle$State] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Object obj;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getUiActions().LIZLLL.invoke().booleanValue()) {
            this.f = findViewById(R.id._380_res_0x7f0ac3df);
            this.g = (TextView) findViewById(R.id._2je_res_0x7f0ab986);
            this.h = (ImageView) findViewById(R.id.m71);
            this.i = (ViewGroup) findViewById(R.id.dc__res_0x7f0a1a59);
            this.a = (EditText) findViewById(R.id.hyi);
            this.e = (TextView) findViewById(R.id._3fm_res_0x7f0abf3a);
            this.j = (LinearLayout) findViewById(R.id.pk0);
            this.k = (DuxButton) findViewById(R.id.chi);
            obj = 0;
            i = 2;
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailEditScene$initKnowledgeDetailView$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((C1897830zNS) obj2).LIZJ;
                }
            }, null, new ALambdaS921S0100000_37(this, 465), 2, null);
        } else {
            this.a = (EditText) findViewById(R.id.hyi);
            this.b = (EditText) findViewById(R.id.hw7);
            this.e = (TextView) findViewById(R.id._3fm_res_0x7f0abf3a);
            obj = 0;
            i = 2;
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailEditScene$initNormalDetailView$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((C1897830zNS) obj2).LIZJ;
                }
            }, null, new ALambdaS921S0100000_37(this, 466), 2, null);
        }
        this.c = (EditText) findViewById(R.id.hwp);
        this.d = (TextView) findViewById(R.id._1lh_res_0x7f0ab38e);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailEditScene$initAbstractView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((C1897830zNS) obj2).LIZLLL;
            }
        }, obj, new ALambdaS921S0100000_37(this, 464), i, obj);
        View viewFindViewById = findViewById(R.id._1wq_res_0x7f0ab555);
        if (viewFindViewById != null) {
            C1373670lk2.LIZLLL(viewFindViewById, new ALambdaS868S0100000_37(this, 393));
        }
        View viewFindViewById2 = findViewById(R.id._1wr_res_0x7f0ab556);
        if (viewFindViewById2 != null) {
            C1373670lk2.LIZLLL(viewFindViewById2, new ALambdaS868S0100000_37(this, 394));
        }
        new C1363400lTT(getActivity(), obj, obj).LIZIZ(new InterfaceC1363420lTV() { // from class: X.0QcG
            @Override // X.InterfaceC1363420lTV
            public final void keyBoardModify(int i2) {
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardShow(int i2) {
                View viewFindViewById3;
                this.a.getView().setTranslationY(-i2);
                View view2 = this.a.getView();
                Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
                ViewExtensionsKt.LJIIIIZZ(view2);
                Activity activity = this.a.getActivity();
                if (activity != null && (viewFindViewById3 = activity.findViewById(R.id._3v_res_0x7f0a04fe)) != null) {
                    viewFindViewById3.setBackground(this.a.getResources().getDrawable(R.drawable.__res_0x7f080520));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v12, types: [T, android.graphics.drawable.Drawable] */
            @Override // X.InterfaceC1363420lTV
            public final void keyBoardHide(int i2) {
                View viewFindViewById3;
                View view2 = this.a.getView();
                Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
                ViewExtensionsKt.makeGone(view2);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = ContextCompat.getDrawable(C0QWZ.LIZ(), R.drawable.__res_0x7f08051e);
                }
                Drawable drawable = (Drawable) callScope.getCallResult().value;
                Activity activity = this.a.getActivity();
                if (activity != null && (viewFindViewById3 = activity.findViewById(R.id._3v_res_0x7f0a04fe)) != null) {
                    viewFindViewById3.setBackground(drawable);
                }
                this.a.getUiActions().LIZJ.invoke();
            }
        });
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (getUiActions().LIZLLL.invoke().booleanValue()) {
            i = R.layout.__res_0x7f0d0186;
        } else {
            i = R.layout.__res_0x7f0d0185;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static List LLJJIJIL(ChapterDetailEditScene chapterDetailEditScene, int i, TextView textView, int i2) {
        boolean z;
        if ((i2 & 2) != 0) {
            textView = null;
        }
        if ((i2 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        chapterDetailEditScene.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1883040yzb(chapterDetailEditScene, i, textView, z));
        return arrayList;
    }
}
