package com.ss.android.ugc.aweme.search.component.ui.input.content;

import X.C0K2I;
import X.C1201500hGL;
import X.C1201910hH0;
import X.C1202310hHe;
import X.C1202650hIC;
import X.C1203010hIm;
import X.C1203040hIp;
import X.C178600fd;
import android.text.TextPaint;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.a3;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class AiInputContentHintPresenter extends BaseAiInputPresenter implements OnBreakPointChangeListener {
    public SearchEditText i;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        DuxWindowAdaptManager.LJIJI(this);
    }

    public final void c0() {
        boolean z;
        boolean z2;
        NextLiveData nextLiveData;
        Object next;
        String strLIZ;
        Object value;
        NextLiveData nextLiveData2;
        MutableLiveData<C1202310hHe> mutableLiveData;
        C1202310hHe value2;
        String str;
        MutableLiveData<C1202310hHe> mutableLiveData2;
        C1202310hHe value3;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        C1203040hIp c1203040hIpV;
        NextLiveData<a3> nextLiveData5;
        NextLiveData<a3> nextLiveData6;
        a3 value4;
        NextLiveData<String> nextLiveData7;
        NextLiveData<String> nextLiveData8;
        String value5;
        C1203010hIm c1203010hImT;
        NextLiveData<Boolean> nextLiveData9;
        C1203010hIm c1203010hImT2;
        NextLiveData<Boolean> nextLiveData10;
        C1203010hIm c1203010hImT3;
        NextLiveData<Integer> nextLiveData11;
        Integer value6;
        C1201500hGL c1201500hGLW;
        NextLiveData<Boolean> nextLiveData12;
        if ((QPresenterKt.getContext(this).getResources().getConfiguration().uiMode & 48) == 32) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            SearchEditText searchEditText = this.i;
            if (searchEditText != null) {
                searchEditText.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
            }
        } else {
            SearchEditText searchEditText2 = this.i;
            if (searchEditText2 != null) {
                searchEditText2.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            }
        }
        C1203010hIm c1203010hImT4 = T();
        if (c1203010hImT4 != null && (nextLiveData8 = c1203010hImT4.a) != null && (value5 = nextLiveData8.getValue()) != null && StringExtKt.isNotNullOrEmpty(value5) && (c1203010hImT = T()) != null && (nextLiveData9 = c1203010hImT.e) != null && Intrinsics.areEqual(nextLiveData9.getValue(), Boolean.TRUE) && (c1203010hImT2 = T()) != null && (nextLiveData10 = c1203010hImT2.b) != null && Intrinsics.areEqual(nextLiveData10.getValue(), Boolean.TRUE) && (c1203010hImT3 = T()) != null && (nextLiveData11 = c1203010hImT3.d) != null && (value6 = nextLiveData11.getValue()) != null && value6.intValue() == 1 && (c1201500hGLW = W()) != null && (nextLiveData12 = c1201500hGLW.a) != null && Intrinsics.areEqual(nextLiveData12.getValue(), Boolean.FALSE)) {
            z2 = true;
        } else {
            z2 = false;
        }
        String string = null;
        if (z2) {
            if (C178600fd.LIZ) {
                SearchEditText searchEditText3 = this.i;
                if (searchEditText3 != null) {
                    searchEditText3.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
                }
            } else {
                SearchEditText searchEditText4 = this.i;
                if (searchEditText4 != null) {
                    searchEditText4.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1B84FF"));
                }
            }
            C1203010hIm c1203010hImT5 = T();
            if (c1203010hImT5 != null && (nextLiveData7 = c1203010hImT5.a) != null) {
                strLIZ = nextLiveData7.getValue();
                string = strLIZ;
            }
        } else {
            C1203040hIp c1203040hIpV2 = V();
            if (c1203040hIpV2 != null && (nextLiveData4 = c1203040hIpV2.a) != null && Intrinsics.areEqual(nextLiveData4.getValue(), Boolean.TRUE) && (c1203040hIpV = V()) != null && (nextLiveData5 = c1203040hIpV.c) != null && nextLiveData5.getValue() != null) {
                C1203040hIp c1203040hIpV3 = V();
                if (c1203040hIpV3 != null && (nextLiveData6 = c1203040hIpV3.c) != null && (value4 = nextLiveData6.getValue()) != null) {
                    strLIZ = value4.LIZ();
                    string = strLIZ;
                }
            } else {
                C1202650hIC c1202650hICZ = Z();
                if (c1202650hICZ != null && (nextLiveData3 = c1202650hICZ.o) != null && Intrinsics.areEqual(nextLiveData3.getValue(), Boolean.FALSE)) {
                    string = QPresenterKt.getActivity(this).getString(R.string.__res_0x7f117827);
                } else {
                    C1203040hIp c1203040hIpV4 = V();
                    if (c1203040hIpV4 != null && (mutableLiveData = c1203040hIpV4.d) != null && (value2 = mutableLiveData.getValue()) != null && (str = value2.LIZ) != null && StringExtKt.isNotNullOrEmpty(str)) {
                        C1203040hIp c1203040hIpV5 = V();
                        if (c1203040hIpV5 != null && (mutableLiveData2 = c1203040hIpV5.d) != null && (value3 = mutableLiveData2.getValue()) != null) {
                            strLIZ = value3.LIZ;
                            string = strLIZ;
                        }
                    } else {
                        C1202650hIC c1202650hICZ2 = Z();
                        if (c1202650hICZ2 != null && (nextLiveData = c1202650hICZ2.e) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
                            SearchAiDeepThinkConfigSettings.LIZ.getClass();
                            List<C1201910hH0> listLJFF = SearchAiDeepThinkConfigSettings.LIZ().LJFF();
                            if (listLJFF != null) {
                                Iterator<T> it = listLJFF.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        Integer numLIZLLL = ((C1201910hH0) next).LIZLLL();
                                        C1202650hIC c1202650hICZ3 = Z();
                                        if (c1202650hICZ3 != null && (nextLiveData2 = c1202650hICZ3.f) != null) {
                                            value = nextLiveData2.getValue();
                                        } else {
                                            value = null;
                                        }
                                        if (Intrinsics.areEqual(numLIZLLL, value)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                C1201910hH0 c1201910hH0 = (C1201910hH0) next;
                                if (c1201910hH0 != null && (strLIZ = c1201910hH0.LIZ()) != null && StringExtKt.isNotNullOrEmpty(strLIZ)) {
                                    string = strLIZ;
                                }
                            }
                        } else {
                            string = QPresenterKt.getActivity(this).getString(R.string.__res_0x7f117827);
                        }
                    }
                }
            }
        }
        String strB0 = b0(string);
        SearchEditText searchEditText5 = this.i;
        if (searchEditText5 != null) {
            if (strB0 == null) {
                strB0 = QPresenterKt.getActivity(this).getString(R.string.__res_0x7f117827);
                Intrinsics.checkNotNullExpressionValue(strB0, "getString(...)");
            }
            searchEditText5.setHint(strB0);
        }
    }

    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
    public final void onChange(BreakPointUpdate breakPointUpdate) {
        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
        c0();
    }

    public final String b0(final String str) {
        int i = 1;
        if (str != null && str.length() != 0) {
            final SearchEditText searchEditText = this.i;
            if (searchEditText == null) {
                return str;
            }
            if (searchEditText.getWidth() == 0) {
                TimonTransmit.android_view_View_post(searchEditText, new Runnable() { // from class: X.0hIs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        searchEditText.setHint(this.b0(str));
                    }
                });
                return str;
            }
            float width = ((searchEditText.getWidth() - searchEditText.getPaddingLeft()) - searchEditText.getPaddingRight()) * 0.75f;
            TextPaint paint = searchEditText.getPaint();
            if (paint.measureText(str) <= width) {
                return str;
            }
            int length = str.length();
            int i2 = 0;
            while (i <= length) {
                int i3 = (i + length) / 2;
                String strSubstring = str.substring(0, i3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring);
                sb.append("...");
                if (paint.measureText(StringBuilderCache.release(sb)) <= width) {
                    i = i3 + 1;
                    i2 = i3;
                } else {
                    length = i3 - 1;
                }
            }
            if (i2 <= 0) {
                return "...";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            String strSubstring2 = str.substring(0, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb2.append(strSubstring2);
            sb2.append("...");
            return StringBuilderCache.release(sb2);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Integer> nextLiveData;
        NextLiveData<String> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<Unit> nextLiveData4;
        MutableLiveData<C1202310hHe> mutableLiveData;
        NextLiveData<Boolean> nextLiveData5;
        NextLiveData<a3> nextLiveData6;
        NextLiveData<Boolean> nextLiveData7;
        this.i = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwm);
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData7 = c1202650hICZ.o) != null) {
            nextLiveData7.observe(getQContext().lifecycleOwner(), new C0K2I(new ALambdaS910S0100000_26(this, 441)));
        }
        C1203040hIp c1203040hIpV = V();
        if (c1203040hIpV != null && (nextLiveData6 = c1203040hIpV.c) != null) {
            nextLiveData6.observe(getQContext().lifecycleOwner(), new C0K2I(new ALambdaS910S0100000_26(this, 442)));
        }
        C1203040hIp c1203040hIpV2 = V();
        if (c1203040hIpV2 != null && (nextLiveData5 = c1203040hIpV2.a) != null) {
            nextLiveData5.observe(getQContext().lifecycleOwner(), new C0K2I(new ALambdaS910S0100000_26(this, 443)));
        }
        C1203040hIp c1203040hIpV3 = V();
        if (c1203040hIpV3 != null && (mutableLiveData = c1203040hIpV3.d) != null) {
            mutableLiveData.observe(QPresenterKt.getActivity(this), new C0K2I(new ALambdaS910S0100000_26(this, 444)));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData4 = c1202650hICZ2.b) != null) {
            nextLiveData4.observe(QPresenterKt.getActivity(this), new C0K2I(new ALambdaS910S0100000_26(this, 445)));
        }
        C1203010hIm c1203010hImT = T();
        if (c1203010hImT != null && (nextLiveData3 = c1203010hImT.b) != null) {
            nextLiveData3.observe(QPresenterKt.getActivity(this), new C0K2I(new ALambdaS910S0100000_26(this, 446)));
        }
        C1203010hIm c1203010hImT2 = T();
        if (c1203010hImT2 != null && (nextLiveData2 = c1203010hImT2.a) != null) {
            nextLiveData2.observe(QPresenterKt.getActivity(this), new C0K2I(new ALambdaS910S0100000_26(this, 447)));
        }
        C1203010hIm c1203010hImT3 = T();
        if (c1203010hImT3 != null && (nextLiveData = c1203010hImT3.d) != null) {
            nextLiveData.observe(QPresenterKt.getActivity(this), new C0K2I(new ALambdaS910S0100000_26(this, 448)));
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        DuxWindowAdaptManager.LIZJ(this);
    }
}
