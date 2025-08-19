package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import X.AbstractC1840380xsn;
import X.C0XNL;
import X.C1220130hkO;
import X.C1435805cv;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS455S0200000_36;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelSearchOpenKeyboardClickMob;
import com.ss.android.ugc.aweme.im.sdk.relations.FixedSizeLinearLayoutManager;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.SearchHeadListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.SearchHeadListViewV2;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SearchHeadListViewV2 extends LinearLayout {
    public final View a;
    public final RecyclerView b;
    public final ImageView c;
    public final EditText d;
    public final ImageView e;
    public final SearchHeadListAdapter f;
    public AbstractC1840380xsn<?> g;
    public int h;
    public boolean i;
    public boolean j;
    public int k;

    public final int getSoftInputMode() {
        return this.k;
    }

    public final void LIZ() {
        EditText editText = this.d;
        if (editText != null) {
            editText.clearFocus();
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        C1220130hkO.LIZJ((Activity) context, this.d);
    }

    public final void setListViewModel(AbstractC1840380xsn<?> abstractC1840380xsn) {
        this.g = abstractC1840380xsn;
    }

    public final void setSoftInputMode(int i) {
        this.k = i;
    }

    public final void setHeadListMaxWidth(int i) {
        FixedSizeLinearLayoutManager fixedSizeLinearLayoutManager;
        this.h = i;
        RecyclerView recyclerView = this.b;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof FixedSizeLinearLayoutManager) && (fixedSizeLinearLayoutManager = (FixedSizeLinearLayoutManager) layoutManager) != null) {
            fixedSizeLinearLayoutManager.a = i;
        }
    }

    public final void setIsReverse(boolean z) {
        LinearLayoutManager linearLayoutManager;
        this.i = z;
        RecyclerView recyclerView = this.b;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof FixedSizeLinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            linearLayoutManager.setReverseLayout(z);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.SearchHeadListViewV2", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_SearchHeadListViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchHeadListViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1b39, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kkm);
        this.b = recyclerView;
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ka__res_0x7f0a4648);
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w8m);
        this.d = editText;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dtd);
        this.e = imageView;
        SearchHeadListAdapter searchHeadListAdapter = new SearchHeadListAdapter((LifecycleOwner) context, new ALambdaS920S0100000_36(this, 397));
        this.f = searchHeadListAdapter;
        this.h = UIUtils.getScreenWidth(context) - ((int) UIUtils.dip2Px(context, 95.0f));
        this.i = true;
        this.j = true;
        this.k = 48;
        if (recyclerView != null) {
            FixedSizeLinearLayoutManager fixedSizeLinearLayoutManager = new FixedSizeLinearLayoutManager(context);
            fixedSizeLinearLayoutManager.a = this.h;
            recyclerView.setLayoutManager(fixedSizeLinearLayoutManager);
            recyclerView.setAdapter(searchHeadListAdapter);
            recyclerView.setHorizontalScrollBarEnabled(true);
            recyclerView.setScrollBarStyle(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
        }
        if (editText != null) {
            editText.setOnKeyListener(new View.OnKeyListener() { // from class: X.0xt4
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    RecyclerView recyclerView2;
                    String str;
                    if (i != 66) {
                        int itemCount = 0;
                        if (i == 67 && keyEvent.getAction() == 0) {
                            AbstractC1840380xsn<?> abstractC1840380xsn = this.a.g;
                            if (abstractC1840380xsn == null || (str = abstractC1840380xsn.e) == null || str.length() == 0) {
                                SearchHeadListViewV2 searchHeadListViewV2 = this.a;
                                RecyclerView recyclerView3 = searchHeadListViewV2.b;
                                if (recyclerView3 != null && recyclerView3.getChildCount() > 0 && (recyclerView2 = searchHeadListViewV2.b) != null) {
                                    if (!searchHeadListViewV2.i) {
                                        itemCount = searchHeadListViewV2.f.getItemCount() - 1;
                                    }
                                    recyclerView2.scrollToPosition(itemCount);
                                }
                                AbstractC1840380xsn<?> abstractC1840380xsn2 = this.a.g;
                                if (abstractC1840380xsn2 != null) {
                                    abstractC1840380xsn2.ll1();
                                }
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    this.a.LIZ();
                    return true;
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText, new ATListenerS455S0200000_36(context, this, 2));
        }
        if (IMSharePanelSearchOpenKeyboardClickMob.LIZ()) {
            if (editText != null) {
                editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0MQJ
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        if (z && IMSharePanelSearchOpenKeyboardClickMob.LIZ()) {
                            String str = C1848800y6N.LIZ;
                            C1866710yZG.LJFF("im_share_list_enter_search", ((C1849320y7D) C1866710yZG.LIZLLL()).builder());
                        }
                    }
                });
                editText.addTextChangedListener(new TextWatcher() { // from class: X.0xt5
                    @Override // android.text.TextWatcher
                    public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                        Intrinsics.checkNotNullParameter(s, "s");
                    }

                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable editable) {
                        String string;
                        AbstractC1840380xsn<?> abstractC1840380xsn = this.a.g;
                        if (abstractC1840380xsn != null) {
                            if (editable != null) {
                                string = editable.toString();
                            } else {
                                string = null;
                            }
                            abstractC1840380xsn.e = string;
                        }
                        if (editable != null && editable.length() != 0) {
                            AbstractC1840380xsn<?> abstractC1840380xsn2 = this.a.g;
                            if (abstractC1840380xsn2 != null) {
                                abstractC1840380xsn2.search(editable.toString());
                                return;
                            }
                            return;
                        }
                        AbstractC1840380xsn<?> abstractC1840380xsn3 = this.a.g;
                        if (abstractC1840380xsn3 == null) {
                            return;
                        }
                        abstractC1840380xsn3.ql1(false, "search");
                    }

                    @Override // android.text.TextWatcher
                    public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                        ImageView imageView2;
                        ImageView imageView3;
                        ImageView imageView4;
                        Intrinsics.checkNotNullParameter(s, "s");
                        if (!TextUtils.isEmpty(s) && (imageView4 = this.a.e) != null && imageView4.getVisibility() == 8) {
                            ImageView imageView5 = this.a.e;
                            if (imageView5 != null) {
                                imageView5.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        if (!TextUtils.isEmpty(s) || (imageView2 = this.a.e) == null || imageView2.getVisibility() != 0 || (imageView3 = this.a.e) == null) {
                            return;
                        }
                        imageView3.setVisibility(8);
                    }
                });
            }
        } else if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0xt5
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String string;
                    AbstractC1840380xsn<?> abstractC1840380xsn = this.a.g;
                    if (abstractC1840380xsn != null) {
                        if (editable != null) {
                            string = editable.toString();
                        } else {
                            string = null;
                        }
                        abstractC1840380xsn.e = string;
                    }
                    if (editable != null && editable.length() != 0) {
                        AbstractC1840380xsn<?> abstractC1840380xsn2 = this.a.g;
                        if (abstractC1840380xsn2 != null) {
                            abstractC1840380xsn2.search(editable.toString());
                            return;
                        }
                        return;
                    }
                    AbstractC1840380xsn<?> abstractC1840380xsn3 = this.a.g;
                    if (abstractC1840380xsn3 == null) {
                        return;
                    }
                    abstractC1840380xsn3.ql1(false, "search");
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    ImageView imageView2;
                    ImageView imageView3;
                    ImageView imageView4;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (!TextUtils.isEmpty(s) && (imageView4 = this.a.e) != null && imageView4.getVisibility() == 8) {
                        ImageView imageView5 = this.a.e;
                        if (imageView5 != null) {
                            imageView5.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (!TextUtils.isEmpty(s) || (imageView2 = this.a.e) == null || imageView2.getVisibility() != 0 || (imageView3 = this.a.e) == null) {
                        return;
                    }
                    imageView3.setVisibility(8);
                }
            });
        }
        C1435805cv.LIZJ(imageView, "删除");
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2887));
        }
    }
}
