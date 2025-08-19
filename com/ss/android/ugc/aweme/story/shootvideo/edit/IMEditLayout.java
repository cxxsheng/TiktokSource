package com.ss.android.ugc.aweme.story.shootvideo.edit;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C08LS;
import X.C0XNL;
import Y.ACListenerS54S0100000_17;
import Y.AObjectS308S0100000_17;
import Y.AObjectS60S1100000_17;
import Y.AObserverS247S0100000_17;
import Y.ARunnableS343S0100000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.story.shootvideo.brushsticker.view.IMBrushLayout;
import com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditLayout;
import com.ss.android.vesdk.VESize;
import defpackage.v2;
import kotlin.Pair;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class IMEditLayout extends FrameLayout {
    public View a;
    public View b;
    public boolean c;
    public TextView d;
    public boolean e;
    public boolean f;
    public C08LS g;

    public void setEditMenuListener(C08LS c08ls) {
        this.g = c08ls;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.edi.IMEditLayout", "com_ss_android_ugc_aweme_story_shootvideo_edit_IMEditLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public IMEditLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractViewOnClickListenerC693200R0x abstractViewOnClickListenerC693200R0x = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0SXt
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) throws Throwable {
                char c;
                float f;
                float f2;
                FilterBean first;
                C0SY6 c0sy6;
                AppCompatActivity appCompatActivity;
                VESize vESizeLJJ;
                int i;
                int i2;
                IMEditLayout iMEditLayout = this.d;
                iMEditLayout.getClass();
                C0SY7 c0sy7 = null;
                if (view.getId() == R.id.tv_text) {
                    c = 1;
                } else if (view.getId() == R.id._1_1_res_0x7f0ab7e1) {
                    c = 4;
                } else if (view.getId() == R.id._3av_res_0x7f0abe7b) {
                    c = 2;
                } else if (view.getId() == R.id._2vg_res_0x7f0abb6d) {
                    c = 3;
                } else if (view.getId() == R.id.anp) {
                    c = 5;
                } else {
                    if (view.getId() != R.id._2qo_res_0x7f0abaac) {
                        return;
                    }
                    boolean z = !iMEditLayout.e;
                    iMEditLayout.e = z;
                    if (z) {
                        iMEditLayout.d.setText("静音");
                        Drawable drawable = iMEditLayout.getResources().getDrawable(R.drawable.__res_0x7f082698);
                        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        iMEditLayout.d.setCompoundDrawables(null, drawable, null, null);
                    } else {
                        iMEditLayout.d.setText("声音");
                        Drawable drawable2 = iMEditLayout.getResources().getDrawable(R.drawable.__res_0x7f082699);
                        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                        iMEditLayout.d.setCompoundDrawables(null, drawable2, null, null);
                    }
                    c = 6;
                }
                C08LS c08ls = iMEditLayout.g;
                if (c08ls != null && !iMEditLayout.c) {
                    C0SXI c0sxi = ((C727080SXf) c08ls).LIZ;
                    if (c == 1) {
                        if (c0sxi.LJIIJ != null) {
                            C0SXY c0sxy = c0sxi.LJIL;
                            if (c0sxy != null && c0sxy.LJ()) {
                                c0sxi.LJIL.LJJIJLIJ();
                            } else {
                                C0SZP c0szp = c0sxi.LJIIJ;
                                C0S1H c0s1hLIZIZ = c0sxi.LIZIZ();
                                if (c0s1hLIZIZ == null) {
                                    c0szp.getClass();
                                } else if (c0szp.n == null && (i = (vESizeLJJ = c0s1hLIZIZ.LJJ()).width) != 0 && (i2 = vESizeLJJ.height) != 0) {
                                    c0szp.n = c0s1hLIZIZ;
                                    int[] iArrLIZ = C0SWE.LIZ(i, i2, c0szp.c);
                                    c0szp.j = iArrLIZ[0];
                                    c0szp.k = iArrLIZ[1];
                                    c0szp.LJIIIZ();
                                }
                                c0sxi.LJIIJ.LJIIIIZZ(null);
                            }
                        }
                        CreativeMonitorExperiment.LJII("edit_text", new AObjectS60S1100000_17(c0sxi, "click_button", 5));
                    } else if (c == 3) {
                        C0SXL c0sxl = c0sxi.LJIIJJI;
                        if (c0sxl != null) {
                            IMBrushLayout iMBrushLayout = c0sxl.LIZ;
                            if (!iMBrushLayout.e) {
                                iMBrushLayout.getClass();
                                C0SZM.LIZ(null, iMBrushLayout);
                                iMBrushLayout.e = true;
                                C0SYC c0syc = iMBrushLayout.g;
                                if (c0syc != null) {
                                    c0syc.dismiss();
                                }
                            } else {
                                C0S1H c0s1hLIZIZ2 = c0sxi.LIZIZ();
                                if (c0sxl.LIZIZ == null) {
                                    c0sxl.LIZIZ = c0s1hLIZIZ2;
                                    if (c0sxl.LIZ.getBrushView() != null) {
                                        View brushView = c0sxl.LIZ.getBrushView();
                                        VESize vESizeLJJ2 = c0sxl.LIZIZ.LJJ();
                                        AVScreenAdaptPresenter.LIZ.LIZJ(vESizeLJJ2.width, vESizeLJJ2.height, brushView);
                                        ViewGroup.LayoutParams layoutParams = brushView.getLayoutParams();
                                        c0sxl.LIZJ = layoutParams.width;
                                        c0sxl.LIZLLL = layoutParams.height;
                                    }
                                }
                                C0SXL c0sxl2 = c0sxi.LJIIJJI;
                                IMBrushLayout iMBrushLayout2 = c0sxl2.LIZ;
                                int i3 = c0sxl2.LJ;
                                iMBrushLayout2.getClass();
                                C0SZM.LIZIZ(null, iMBrushLayout2);
                                iMBrushLayout2.e = false;
                                C0SYC c0syc2 = iMBrushLayout2.g;
                                if (c0syc2 != null) {
                                    c0syc2.show();
                                }
                                iMBrushLayout2.b.LIZIZ();
                                iMBrushLayout2.b.setSelectColorView(i3);
                                C0S1H c0s1h = c0sxl2.LIZIZ;
                                if (c0s1h != null) {
                                    c0s1h.LJIIIZ();
                                    c0sxl2.LIZIZ.LLILZLL(c0sxl2.LJ);
                                    c0sxl2.LIZIZ.LLJILLL(c0sxl2.LJFF / 720.0f);
                                    if (c0sxl2.LIZIZ.LJLJJI() == 0) {
                                        c0sxl2.LIZ.getCancelView().setVisibility(8);
                                    } else {
                                        c0sxl2.LIZ.getCancelView().setVisibility(0);
                                    }
                                }
                            }
                        }
                        CreativeMonitorExperiment.LJII("edit_brush", new AObjectS60S1100000_17(c0sxi, "edit_brush", 6));
                    } else if (c == 4) {
                        C727250SXw c727250SXw = c0sxi.LIZIZ;
                        if (c727250SXw != null) {
                            if (c727250SXw.LJ == null) {
                                C727270SXy c727270SXy = new C727270SXy(c727250SXw.LIZJ, c727250SXw.LIZLLL);
                                C0GX3 c0gx3 = c727250SXw.LJII;
                                C727260SXx c727260SXx = c727270SXy.LIZ;
                                c727260SXx.LIZLLL = c0gx3;
                                c727260SXx.LIZJ = new C727200SXr(c727250SXw);
                                c727270SXy.LIZ.LJ = new C0SY5(C2268221DjV.LIZ().LJJZZI().getEffectPlatform());
                                c727270SXy.LIZ.LJFF = c727250SXw.LIZIZ.getEditContextModel();
                                EditReportModel editReportModel = c727250SXw.LIZIZ.getEditReportModel();
                                C727260SXx c727260SXx2 = c727270SXy.LIZ;
                                c727260SXx2.LJI = editReportModel;
                                c727260SXx2.LJII = c727250SXw.LJIIIIZZ;
                                C727230SXu c727230SXu = new C727230SXu(c727260SXx2, c727270SXy.LIZIZ, c727270SXy.LIZJ);
                                c727250SXw.LJ = c727230SXu;
                                FilterBean filterBean = c727250SXw.LIZ;
                                if (filterBean != null && (appCompatActivity = c727230SXu.c) != null) {
                                    C505910Jly.Zk1(appCompatActivity, filterBean);
                                }
                            }
                            final C727230SXu c727230SXu2 = c727250SXw.LJ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c727230SXu2.b);
                            final AppCompatActivity appCompatActivity2 = c727230SXu2.c;
                            FrameLayout frameLayout = c727230SXu2.b;
                            if (c727230SXu2.a == null) {
                                appCompatActivity2.getLifecycle().addObserver(c727230SXu2);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(appCompatActivity2), R.layout.__res_0x7f0d02d2, frameLayout, false);
                                c727230SXu2.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y3p);
                                c727230SXu2.g = (FilterBeautySeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c727230SXu2.a, R.id.wt__res_0x7f0a954e);
                                if (c727230SXu2.q.booleanValue()) {
                                    c727230SXu2.g.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0SY1
                                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                                        public final void onStartTrackingTouch(SeekBar seekBar) {
                                        }

                                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                                        public final void onStopTrackingTouch(SeekBar seekBar) {
                                            C727230SXu c727230SXu3 = c727230SXu2;
                                            FilterBean filterBean2 = c727230SXu3.h;
                                            if (filterBean2 != null && c727230SXu3.r != null) {
                                                c727230SXu3.f2206m.LIZ(filterBean2);
                                            }
                                        }

                                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                                        public final void onProgressChanged(SeekBar seekBar, int i4, boolean z2) {
                                            C727230SXu c727230SXu3 = c727230SXu2;
                                            FilterBean filterBean2 = c727230SXu3.h;
                                            if (filterBean2 != null && c727230SXu3.r != null) {
                                                c727230SXu3.f2206m.LIZIZ(filterBean2, i4);
                                            }
                                        }
                                    });
                                } else {
                                    c727230SXu2.g.setVisibility(8);
                                }
                                c727230SXu2.e = new C1FIH(frameLayout, c727230SXu2.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c727230SXu2.a, R.id.y5v), new ACListenerS54S0100000_17(c727230SXu2, 88));
                                c727230SXu2.e.LIZ = new C0SKB() { // from class: X.0SXv
                                    @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                    public final void LIZ() {
                                        c727230SXu2.f.a.markState(Lifecycle.State.CREATED);
                                        c727230SXu2.f2206m.onDismiss();
                                    }

                                    @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                    public final void LIZIZ() {
                                        c727230SXu2.f.a.markState(Lifecycle.State.STARTED);
                                        ((C505910Jly) ViewModelProviders.of(appCompatActivity2).get(C505910Jly.class)).Yk1().setValue(new Pair<>(c727230SXu2.h, null));
                                        c727230SXu2.f2206m.onShow();
                                    }
                                };
                                C0SYB c0syb = c727230SXu2.n;
                                InterfaceC1368210lbE interfaceC1368210lbE = c727230SXu2.s;
                                LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c727230SXu2.a, R.id.in7);
                                EditReportModel editReportModel2 = c727230SXu2.j;
                                EditContextModel editContextModel = c727230SXu2.k;
                                boolean z2 = c727230SXu2.i;
                                if (c727230SXu2.q.booleanValue()) {
                                    c0sy6 = new C0SY6(c727230SXu2);
                                } else {
                                    c0sy6 = null;
                                }
                                if (c727230SXu2.q.booleanValue()) {
                                    c0sy7 = new C0SY7(c727230SXu2);
                                }
                                c727230SXu2.d = new C1367150lZW(appCompatActivity2, c0syb, interfaceC1368210lbE, linearLayout, editReportModel2, editContextModel, z2, c0sy6, c0sy7);
                                C505910Jly c505910Jly = (C505910Jly) ViewModelProviders.of(appCompatActivity2).get(C505910Jly.class);
                                if (c505910Jly.a == null) {
                                    c505910Jly.a = new MutableLiveData<>();
                                }
                                c505910Jly.a.observe(appCompatActivity2, new AObserverS247S0100000_17(c727230SXu2, 33));
                                ((C505910Jly) ViewModelProviders.of(appCompatActivity2).get(C505910Jly.class)).Yk1().observe(c727230SXu2.f, new AObserverS247S0100000_17(c727230SXu2, 34));
                            } else {
                                C1367150lZW c1367150lZW = c727230SXu2.d;
                                C1367070lZO c1367070lZO = c1367150lZW.g;
                                if (c1367070lZO != null) {
                                    c1367070lZO.notifyDataSetChanged();
                                    Pair<FilterBean, String> value = ((C505910Jly) ViewModelProviders.of(c1367150lZW.e).get(C505910Jly.class)).Yk1().getValue();
                                    if (value != null && (first = value.getFirst()) != null) {
                                        c1367150lZW.LIZIZ(first);
                                        c1367150lZW.g.LLLLLILLIL(first);
                                    }
                                }
                            }
                            c727230SXu2.e.startTransition(new C696830REw());
                            C0GX3 c0gx32 = c727230SXu2.o;
                            if (c0gx32 != null) {
                                c0gx32.LJJLIL(c727230SXu2.p);
                            }
                            c0sxi.LJIIIZ(false, false);
                            CreativeMonitorExperiment.LJII("click_modify_entrance", new AObjectS60S1100000_17(c0sxi, "click_modify_entrance", 6));
                        }
                    } else if (c == 2) {
                        InterfaceC727030SXa interfaceC727030SXa = c0sxi.LJFF;
                        if (interfaceC727030SXa != null) {
                            interfaceC727030SXa.LJIILLIIL();
                        }
                    } else if (c == 5) {
                        c0sxi.LJII.v4();
                    } else if (c == 6) {
                        float f3 = 0.0f;
                        if (c0sxi.LIZIZ() != null) {
                            C0S1H c0s1hLIZIZ3 = c0sxi.LIZIZ();
                            if (c0sxi.LIZ.e) {
                                f2 = 0.0f;
                            } else {
                                f2 = 0.5f;
                            }
                            c0s1hLIZIZ3.LLIILII(0, 0, f2);
                        }
                        C719100S2n c719100S2n = c0sxi.LIZJ;
                        if (c719100S2n.g == null) {
                            c719100S2n.g = new MutableLiveData<>();
                        }
                        MutableLiveData<VEVolumeChangeOp> mutableLiveData = c719100S2n.g;
                        if (c0sxi.LIZ.e) {
                            f = 0.0f;
                        } else {
                            f = 0.5f;
                        }
                        mutableLiveData.postValue(VEVolumeChangeOp.ofMusic(f));
                        VideoPublishEditModel videoPublishEditModel = c0sxi.LIZLLL;
                        if (!c0sxi.LIZ.e) {
                            f3 = 0.5f;
                        }
                        videoPublishEditModel.voiceVolume = f3;
                        videoPublishEditModel.musicVolume = f3;
                        CreativeMonitorExperiment.LJII("mute_microphone", new AObjectS308S0100000_17(c0sxi, 32));
                    } else {
                        c0sxi.getClass();
                    }
                }
                iMEditLayout.c = true;
                TimonTransmit.android_view_View_postDelayed(iMEditLayout, new ARunnableS343S0100000_4(iMEditLayout, 10), 300L);
            }
        };
        this.f = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2144, (ViewGroup) null);
        this.a = viewInflate;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_text), abstractViewOnClickListenerC693200R0x);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._2vg_res_0x7f0abb6d), abstractViewOnClickListenerC693200R0x);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._1_1_res_0x7f0ab7e1), abstractViewOnClickListenerC693200R0x);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.anp), abstractViewOnClickListenerC693200R0x);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._2qo_res_0x7f0abaac);
        this.d = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, abstractViewOnClickListenerC693200R0x);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._3av_res_0x7f0abe7b);
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, abstractViewOnClickListenerC693200R0x);
        addView(this.a);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 40.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
    }
}
