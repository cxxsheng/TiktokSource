package com.ss.android.ugc.aweme.socialnotice.view.diyview;

import X.AbstractC2241501ChV;
import X.C0XNL;
import X.C2243551Cko;
import X.C2243561Ckp;
import X.InterfaceC1757600vjH;
import X.InterfaceC1757610vjI;
import X.InterfaceC2241581Chd;
import X.InterfaceC2243571Ckq;
import X.InterfaceC2243591Cks;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.TagScrollGroup;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class TagScrollGroup extends HorizontalScrollView {
    public static final /* synthetic */ int k = 0;
    public int a;
    public boolean b;
    public final Set<Integer> c;
    public LinearLayout d;
    public AbstractC2241501ChV e;
    public InterfaceC2241581Chd f;
    public boolean g;
    public TransmitHandler h;
    public C2243551Cko i;
    public boolean j;

    public void setOnTagClickListener(InterfaceC1757610vjI interfaceC1757610vjI) {
    }

    public List<View> getAllChildView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ArrayList arrayList = new ArrayList();
        if (this.d != null) {
            for (int i = 0; i < this.d.getChildCount(); i++) {
                try {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.d, i);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.tag10", "gchi1v", "java/lang/Exception", ProfileManager.VERSION);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
        }
        return arrayList;
    }

    public void setAutoScrollToCenter(boolean z) {
        this.j = z;
    }

    public void setCanReverseSelect(boolean z) {
        this.b = z;
    }

    public void setOnSelectListener(InterfaceC2241581Chd interfaceC2241581Chd) {
        this.f = interfaceC2241581Chd;
    }

    public void setClientShowCallBack(InterfaceC2243591Cks interfaceC2243591Cks) {
        this.i = new C2243551Cko();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent = this;
        while (true) {
            if (parent.getParent() == null) {
                break;
            }
            parent = parent.getParent();
            if (parent instanceof ViewPager) {
                parent.requestDisallowInterceptTouchEvent(true);
                break;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setMaxSelectCount(int i) {
        if (((HashSet) this.c).size() > i) {
            ((HashSet) this.c).clear();
        }
        this.a = i;
    }

    public void setOnScrollStateIdleListener(InterfaceC1757600vjH interfaceC1757600vjH) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0vjG
            public int a = Integer.MIN_VALUE;

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    boolean z = true;
                    if (message.what == 1) {
                        int scrollX = this.b.getScrollX();
                        TagScrollGroup tagScrollGroup = this.b;
                        if (!tagScrollGroup.g && this.a == scrollX) {
                            this.a = Integer.MIN_VALUE;
                        } else {
                            this.a = scrollX;
                            TransmitHandler transmitHandler2 = tagScrollGroup.h;
                            if (transmitHandler2 != null) {
                                QmiHandler.removeMessages2(transmitHandler2, 1);
                                tagScrollGroup.h.sendEmptyMessageDelayed(1, 80L);
                            }
                        }
                    } else {
                        z = false;
                    }
                    return z;
                } finally {
                    StackCarrier.restore();
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "TagScrollGroup_setOnScrollStateIdleListener_mHandler");
        this.h = transmitHandler;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        getParent().requestDisallowInterceptTouchEvent(true);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.g = false;
            }
        } else {
            this.g = true;
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.tag10", "com_ss_android_ugc_aweme_socialnotice_view_diyview_TagScrollGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setAdapter(AbstractC2241501ChV abstractC2241501ChV) {
        this.e = abstractC2241501ChV;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        AbstractC2241501ChV abstractC2241501ChV2 = this.e;
        if (abstractC2241501ChV2 != null) {
            List<T> list = abstractC2241501ChV2.LIZ;
            if (list != 0) {
                int size = list.size();
                for (final int i = 0; i < size; i++) {
                    AbstractC2241501ChV abstractC2241501ChV3 = this.e;
                    final View viewLIZ = abstractC2241501ChV3.LIZ(this, abstractC2241501ChV3.LIZ.get(i));
                    if (viewLIZ != null) {
                        this.d.addView(viewLIZ);
                        ViewExtensionFunctionsKt.onDebounceClick(viewLIZ, new Function1() { // from class: X.1Ckr
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                this.LIZ(i, viewLIZ, true);
                                return null;
                            }
                        });
                        if (this.i != null) {
                            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1Ckn
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TagScrollGroup tagScrollGroup = this;
                                    View view = viewLIZ;
                                    int i2 = i;
                                    C2243551Cko c2243551Cko = tagScrollGroup.i;
                                    if (c2243551Cko != null && view != null) {
                                        C2243561Ckp c2243561Ckp = new C2243561Ckp(i2, view);
                                        c2243551Cko.LIZ.put(view, c2243561Ckp);
                                        if (!c2243561Ckp.LIZIZ && c2243561Ckp.LIZ.getLocalVisibleRect(new Rect())) {
                                            c2243561Ckp.LIZIZ = true;
                                        }
                                    }
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    public final void LIZIZ(int i, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.d, i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setSelected(false);
            LIZ(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, z);
        }
    }

    public TagScrollGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 1;
        this.c = new HashSet();
        this.g = false;
        this.j = false;
        setClipToPadding(false);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setVerticalScrollBarEnabled(false);
        addView(this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(int i, View view, boolean z) {
        InterfaceC2241581Chd interfaceC2241581Chd;
        if (view == 0) {
            return;
        }
        if (this.j) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
            smoothScrollTo((view.getLeft() + (view.getWidth() / 2)) - (UIUtils.getScreenWidth(getContext()) / 2), 0);
        }
        if (!view.isSelected()) {
            if (this.a == 1 && ((HashSet) this.c).size() == 1) {
                Integer num = (Integer) ((HashSet) this.c).iterator().next();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.d, num.intValue());
                num.intValue();
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != 0) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setSelected(false);
                    this.e.getClass();
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InterfaceC2243571Ckq) {
                        ((InterfaceC2243571Ckq) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LJLJJL();
                    }
                }
                view.setSelected(true);
                requestChildFocus(view, view);
                this.e.getClass();
                if (view instanceof InterfaceC2243571Ckq) {
                    ((InterfaceC2243571Ckq) view).LJLIIL();
                }
                ((HashSet) this.c).remove(num);
                ((HashSet) this.c).add(Integer.valueOf(i));
            } else {
                if (this.a > 0 && ((HashSet) this.c).size() >= this.a) {
                    return;
                }
                view.setSelected(true);
                requestChildFocus(view, view);
                this.e.getClass();
                if (view instanceof InterfaceC2243571Ckq) {
                    ((InterfaceC2243571Ckq) view).LJLIIL();
                }
                ((HashSet) this.c).add(Integer.valueOf(i));
            }
        } else if (this.b) {
            view.setSelected(false);
            this.e.getClass();
            if (view instanceof InterfaceC2243571Ckq) {
                ((InterfaceC2243571Ckq) view).LJLJJL();
            }
            ((HashSet) this.c).remove(Integer.valueOf(i));
        }
        if (z && (interfaceC2241581Chd = this.f) != null) {
            interfaceC2241581Chd.LIZ(new HashSet(this.c));
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        Collection<C2243561Ckp> collectionValues;
        super.onScrollChanged(i, i2, i3, i4);
        C2243551Cko c2243551Cko = this.i;
        if (c2243551Cko != null) {
            ConcurrentHashMap<View, C2243561Ckp> concurrentHashMap = c2243551Cko.LIZ;
            if ((!concurrentHashMap.isEmpty()) && (collectionValues = concurrentHashMap.values()) != null) {
                for (C2243561Ckp c2243561Ckp : collectionValues) {
                    if (!c2243561Ckp.LIZIZ && c2243561Ckp.LIZ.getLocalVisibleRect(new Rect())) {
                        c2243561Ckp.LIZIZ = true;
                    }
                }
            }
        }
    }
}
