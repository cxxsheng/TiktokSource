package com.ss.android.ugc.aweme.dislike.demension;

import X.C2054307uU;
import X.C679420Qe9;
import X.C782460Ufx;
import X.C841380Wsn;
import X.C841390Wso;
import X.C841400Wsp;
import X.C841410Wsq;
import Y.ACListenerS29S0200000_16;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.ugc.aweme.DislikeEntityStructOpt;
import com.ss.ugc.aweme.DislikeStructOpt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.lang.Character;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DislikePanelAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<DislikeStructOpt> a;
    public final String b;
    public final List<Integer> c;
    public boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        C841400Wsp c841400Wsp = C841390Wso.LIZ;
        Integer numValueOf = null;
        if (C841390Wso.LIZ.LIZJ()) {
            int iIntValue = ((Number) CollectionsKt___CollectionsKt.last((List) this.c)).intValue();
            List<DislikeEntityStructOpt> list = ((DislikeStructOpt) CollectionsKt___CollectionsKt.last((List) this.a)).entitys;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            Intrinsics.checkNotNull(numValueOf);
            return iIntValue + numValueOf.intValue() + 2;
        }
        int iIntValue2 = ((Number) CollectionsKt___CollectionsKt.last((List) this.c)).intValue();
        List<DislikeEntityStructOpt> list2 = ((DislikeStructOpt) CollectionsKt___CollectionsKt.last((List) this.a)).entitys;
        if (list2 != null) {
            numValueOf = Integer.valueOf(list2.size());
        }
        Intrinsics.checkNotNull(numValueOf);
        return iIntValue2 + numValueOf.intValue() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int iIntValue = LLLLIL(i).getSecond().intValue();
        C841400Wsp c841400Wsp = C841390Wso.LIZ;
        if (C841390Wso.LIZ.LIZJ()) {
            if (i == getItemCount() - 1) {
                return 2;
            }
            if (iIntValue == 0) {
                return 0;
            }
            return 1;
        }
        if (iIntValue == 0) {
            return 0;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C841380Wsn) && !this.d) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C841400Wsp c841400Wsp = C841390Wso.LIZ;
            if (C841390Wso.LIZ.LIZIZ() == 0) {
                str = "keyword";
            } else {
                str = "origin_voice";
            }
            eventMapBuilderNewBuilder.appendParam("box_type", str);
            eventMapBuilderNewBuilder.appendParam("enter_from", this.b);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_box_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dislike.demension.DislikePanelAdapter", "com.ss.android.ugc.aweme.dislike.demension.DislikePanelAdapter", "onViewAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "0");
            this.d = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere("DISLIKE_PANEL_ADAPTER_ERROR");
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("header offset not found: position = ");
        r1.append(r12);
        r1.append(", headerOffset = ");
        r1.append(kotlin.collections.CollectionsKt___CollectionsKt.joinToString$default(r11.c, null, null, null, 0, null, null, 63, null));
        r1.append(", items = ");
        r1.append(kotlin.collections.CollectionsKt___CollectionsKt.joinToString$default(r11.a, null, null, null, 0, null, kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(108), 31, null));
        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(com.bytedance.memoryx.StringBuilderCache.release(r1));
        r1 = ((java.lang.Number) kotlin.collections.CollectionsKt___CollectionsKt.last((java.util.List) r11.c)).intValue();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> LLLLIL(int r12) {
        /*
            r11 = this;
            java.util.List<java.lang.Integer> r1 = r11.c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r0 = r1.size()
            java.util.ListIterator r1 = r1.listIterator(r0)
        Lc:
            boolean r0 = r1.hasPrevious()
            r2 = -1
            if (r0 == 0) goto L25
            java.lang.Object r0 = r1.previous()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r12 < r0) goto Lc
            int r1 = r1.nextIndex()
            if (r1 != r2) goto L7c
        L25:
            java.lang.String r0 = "DISLIKE_PANEL_ADAPTER_ERROR"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "header offset not found: position = "
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = ", headerOffset = "
            r1.append(r0)
            java.util.List<java.lang.Integer> r2 = r11.c
            r3 = 0
            r6 = 0
            r9 = 63
            r4 = r3
            r5 = r3
            r7 = r3
            r8 = r3
            r10 = r3
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r1.append(r0)
            java.lang.String r0 = ", items = "
            r1.append(r0)
            java.util.List<com.ss.ugc.aweme.DislikeStructOpt> r2 = r11.a
            r0 = 108(0x6c, float:1.51E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r8 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r8 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r8
            r9 = 31
            r4 = r3
            r5 = r3
            r7 = r3
            r10 = r3
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
            java.util.List<java.lang.Integer> r0 = r11.c
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
        L7c:
            java.util.List<java.lang.Integer> r0 = r11.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r12 = r12 - r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dislike.demension.DislikePanelAdapter.LLLLIL(int):kotlin.Pair");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0845, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C782460Ufx(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0844, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C841380Wsn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.b);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0842, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new C841410Wsq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0845, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        return new C782460Ufx(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C782460Ufx c782460Ufx;
        DislikeEntityStructOpt dislikeEntityStructOpt;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Pair<Integer, Integer> pairLLLLIL = LLLLIL(i);
        int iIntValue = pairLLLLIL.getFirst().intValue();
        int iIntValue2 = pairLLLLIL.getSecond().intValue();
        DislikeStructOpt dislikeStructOpt = this.a.get(iIntValue);
        int itemViewType = holder.getItemViewType();
        String str3 = null;
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                if (itemViewType == 2) {
                    final C841380Wsn c841380Wsn = (C841380Wsn) holder;
                    C841400Wsp c841400Wsp = C841390Wso.LIZ;
                    if (c841400Wsp.LIZIZ() == 0) {
                        c841380Wsn.b.setHint("含有关键词的视频将减少推荐");
                        c841380Wsn.d.setText("关键词屏蔽");
                        c841380Wsn.b.setFilters(new InputFilter[]{new InputFilter() { // from class: X.0l1F
                            @Override // android.text.InputFilter
                            public final CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
                                while (i2 < i3) {
                                    if (Character.isLetter(charSequence.charAt(i2))) {
                                        C841380Wsn c841380Wsn2 = c841380Wsn;
                                        char cCharAt = charSequence.charAt(i2);
                                        c841380Wsn2.getClass();
                                        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(cCharAt);
                                        if (unicodeBlockOf == Character.UnicodeBlock.BASIC_LATIN || unicodeBlockOf == Character.UnicodeBlock.LATIN_1_SUPPLEMENT || unicodeBlockOf == Character.UnicodeBlock.LATIN_EXTENDED_A || unicodeBlockOf == Character.UnicodeBlock.LATIN_EXTENDED_B || unicodeBlockOf == Character.UnicodeBlock.LATIN_EXTENDED_ADDITIONAL || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_C || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_D || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS) {
                                            i2++;
                                        } else {
                                            return "";
                                        }
                                    } else {
                                        return "";
                                    }
                                }
                                return null;
                            }
                        }});
                    } else {
                        c841380Wsn.b.setHint("我们将根据你的反馈优化推荐");
                        c841380Wsn.d.setText("填写反馈");
                    }
                    TextView textView = c841380Wsn.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("0/");
                    sb.append(c841400Wsp.LIZ());
                    textView.setText(StringBuilderCache.release(sb));
                    c841380Wsn.b.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0Wsr
                        @Override // android.view.View.OnFocusChangeListener
                        public final void onFocusChange(View view, boolean z) {
                            String str4;
                            if (!c841380Wsn.e) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                C841400Wsp c841400Wsp2 = C841390Wso.LIZ;
                                if (C841390Wso.LIZ.LIZIZ() == 0) {
                                    str4 = "keyword";
                                } else {
                                    str4 = "origin_voice";
                                }
                                eventMapBuilderNewBuilder.appendParam("box_type", str4);
                                eventMapBuilderNewBuilder.appendParam("enter_from", c841380Wsn.a);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_box_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dislike.demension.FooterViewHolder", "com.ss.android.ugc.aweme.dislike.demension.FooterViewHolder$bind$2", "onFocusChange", "(Landroid/view/View;Z)V", "0");
                                c841380Wsn.e = true;
                            }
                        }
                    });
                    c841380Wsn.b.addTextChangedListener(new TextWatcher() { // from class: X.0Wsm
                        public String a = "";

                        @Override // android.text.TextWatcher
                        public final void beforeTextChanged(CharSequence s, int i2, int i3, int i4) {
                            Intrinsics.checkNotNullParameter(s, "s");
                        }

                        @Override // android.text.TextWatcher
                        public final void onTextChanged(CharSequence s, int i2, int i3, int i4) {
                            Intrinsics.checkNotNullParameter(s, "s");
                        }

                        @Override // android.text.TextWatcher
                        public final void afterTextChanged(Editable s) {
                            double d;
                            Intrinsics.checkNotNullParameter(s, "s");
                            C841380Wsn c841380Wsn2 = c841380Wsn;
                            String string = s.toString();
                            c841380Wsn2.getClass();
                            if (C841380Wsn.h2(string) > C841390Wso.LIZ.LIZ()) {
                                c841380Wsn.b.removeTextChangedListener(this);
                                c841380Wsn.getClass();
                                int length = s.length();
                                double d2 = 0.0d;
                                int i2 = 0;
                                for (int i3 = 0; i3 < length; i3++) {
                                    if (s.charAt(i3) < 128) {
                                        d = 0.5d;
                                    } else {
                                        d = 1.0d;
                                    }
                                    d2 += d;
                                    if (d2 > C841390Wso.LIZ.LIZ()) {
                                        break;
                                    }
                                    i2 = i3;
                                }
                                String string2 = s.subSequence(0, i2 + 1).toString();
                                this.a = string2;
                                c841380Wsn.b.setText(string2);
                                EditText editText = c841380Wsn.b;
                                editText.setSelection(editText.getText().length());
                                c841380Wsn.b.addTextChangedListener(this);
                            } else {
                                this.a = s.toString();
                            }
                            TextView textView2 = c841380Wsn.c;
                            StringBuilder sb2 = StringBuilderCache.get();
                            C841380Wsn c841380Wsn3 = c841380Wsn;
                            String str4 = this.a;
                            c841380Wsn3.getClass();
                            sb2.append((int) Math.ceil(C841380Wsn.h2(str4)));
                            sb2.append('/');
                            sb2.append(C841390Wso.LIZ.LIZ());
                            textView2.setText(StringBuilderCache.release(sb2));
                            List<DislikeEntityStructOpt> list = C679420Qe9.LIZ;
                            String s2 = this.a;
                            Intrinsics.checkNotNullParameter(s2, "s");
                            C679420Qe9.LIZJ = s2;
                            InterfaceC679410Qe8 interfaceC679410Qe8 = C679420Qe9.LIZLLL;
                            if (interfaceC679410Qe8 != null) {
                                interfaceC679410Qe8.LIZ();
                            }
                        }
                    });
                    return;
                }
                return;
            }
            C841410Wsq c841410Wsq = (C841410Wsq) holder;
            int i2 = iIntValue2 - 1;
            List<DislikeEntityStructOpt> list = dislikeStructOpt.entitys;
            if (list != null) {
                dislikeEntityStructOpt = list.get(i2);
            } else {
                dislikeEntityStructOpt = null;
            }
            if (LargeFontModeService.LIZ().isLargeFontMode()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c841410Wsq.itemView, R.id.f84).getLayoutParams().height = (int) DuxUnitExtensionKt.dp2px(52.0f);
            }
            DuxTextView duxTextView = c841410Wsq.a;
            if (dislikeEntityStructOpt != null) {
                str = dislikeEntityStructOpt.preText;
            } else {
                str = null;
            }
            duxTextView.setText(str);
            if (dislikeEntityStructOpt != null && (str2 = dislikeEntityStructOpt.subText) != null && str2.length() != 0) {
                c841410Wsq.b.setVisibility(0);
                DuxTextView duxTextView2 = c841410Wsq.b;
                if (dislikeEntityStructOpt != null) {
                    str3 = dislikeEntityStructOpt.subText;
                }
                duxTextView2.setText(str3);
            } else {
                c841410Wsq.b.setVisibility(8);
            }
            c841410Wsq.h2();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c841410Wsq.itemView, new ACListenerS29S0200000_16(dislikeEntityStructOpt, c841410Wsq, 35));
            return;
        }
        if (!(holder instanceof C782460Ufx) || (c782460Ufx = (C782460Ufx) holder) == null) {
            return;
        }
        String str4 = dislikeStructOpt.text;
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c782460Ufx.itemView, R.id.hte).getLayoutParams().height = (int) DuxUnitExtensionKt.dp2px(28.0f);
        }
        c782460Ufx.a.setText(str4);
    }

    public DislikePanelAdapter(List<DislikeStructOpt> items, String eventType, C2054307uU c2054307uU) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = items;
        this.b = eventType;
        new ArrayList();
        this.c = new ArrayList();
        int i = 0;
        for (DislikeStructOpt dislikeStructOpt : items) {
            ((ArrayList) this.c).add(Integer.valueOf(i));
            List<DislikeEntityStructOpt> list = dislikeStructOpt.entitys;
            int size = 1;
            if (list != null) {
                size = 1 + list.size();
            }
            i += size;
        }
        List<DislikeEntityStructOpt> list2 = C679420Qe9.LIZ;
        C679420Qe9.LJ = ((Number) CollectionsKt___CollectionsKt.last((List) this.c)).intValue();
    }
}
