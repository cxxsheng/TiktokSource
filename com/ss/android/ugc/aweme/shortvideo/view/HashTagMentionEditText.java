package com.ss.android.ugc.aweme.shortvideo.view;

import X.C0TIG;
import X.C0XNL;
import X.C2317371Fga;
import X.C676810QZw;
import X.C701360RWh;
import X.C701690RXo;
import X.C755570Tdg;
import X.C757540Tgr;
import X.C763370TqG;
import X.C763390TqI;
import X.C763400TqJ;
import X.C763430TqM;
import X.C763450TqO;
import X.C765500Tth;
import X.C769960U2d;
import X.InterfaceC759020TjF;
import X.InterfaceC763410TqK;
import X.InterfaceC763420TqL;
import X.InterfaceC838320Wnr;
import Y.AObjectS309S0100000_18;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommerceMaterialType;
import com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService;
import com.ss.android.ugc.aweme.national_task_impl.monitor.CommerceMaterialService;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.HotSpotInfo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.span.HookCommentSpan;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.view.MentionEditText;
import com.ss.android.ugc.aweme.text.TextSpanOpt;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public class HashTagMentionEditText extends MentionEditText implements InterfaceC838320Wnr {
    public static final /* synthetic */ int H = 0;
    public InterfaceC763410TqK A;
    public InterfaceC763420TqL B;
    public InterfaceC759020TjF C;
    public int D;
    public final HashSet<String> E;
    public C0TIG F;
    public C769960U2d G;
    public String v;
    public int w;
    public int x;
    public List<InputFilter> y;
    public C763400TqJ z;

    public String getCreationId() {
        return this.v;
    }

    public C769960U2d getHashTagsModule() {
        return this.G;
    }

    @Override // X.InterfaceC838320Wnr
    public int getHookAtMaxWidth() {
        return this.w;
    }

    public int getVideoType() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.view.MentionEditText
    public List<TextExtraStruct> getCompatTextExtraStructList() {
        return getTextExtraStructListWithHashTag();
    }

    public Editable getActualText() {
        InterfaceC763420TqL interfaceC763420TqL = this.B;
        if (interfaceC763420TqL != null) {
            interfaceC763420TqL.LIZ();
        }
        return getText();
    }

    public List<TextExtraStruct> getTextExtraStructListWithHashTag() {
        List<TextExtraStruct> textExtraStructListWithHashTagWithoutListen = getTextExtraStructListWithHashTagWithoutListen();
        C0TIG c0tig = this.F;
        if (c0tig != null) {
            c0tig.fp(textExtraStructListWithHashTagWithoutListen);
        }
        return textExtraStructListWithHashTagWithoutListen;
    }

    private void LJFF() {
        if (C2317371Fga.LJIJI.isChildrenMode()) {
            return;
        }
        addTextChangedListener(new C763370TqG(this));
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061ba8);
    }

    public String getAllHashTagNameAsString() {
        List<TextExtraStruct> textExtraStructListWithHashTagWithoutListen = getTextExtraStructListWithHashTagWithoutListen();
        StringBuilder sb = new StringBuilder("");
        if (!C676810QZw.LIZ(textExtraStructListWithHashTagWithoutListen)) {
            for (int i = 0; i < textExtraStructListWithHashTagWithoutListen.size(); i++) {
                TextExtraStruct textExtraStruct = textExtraStructListWithHashTagWithoutListen.get(i);
                if (i == 0) {
                    sb.append(textExtraStruct.getHashTagName());
                } else {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(textExtraStruct.getHashTagName());
                }
            }
        }
        return sb.toString();
    }

    public final void LJIIL() {
        String string = getText().toString();
        C701360RWh c701360RWh = C701690RXo.LJ().LJFF;
        if (c701360RWh != null && !c701360RWh.LJIIL) {
            Iterator<TaskMentionedUser> it = c701360RWh.LJIIJJI.iterator();
            while (it.hasNext()) {
                if (!string.contains(it.next().getNickname())) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116159, C765500Tth.LIZIZ());
                    CreativeMonitorExperiment.LJII("show_task_activity_warn_toast", new AObjectS309S0100000_18(c701360RWh, 35));
                    c701360RWh.LJIIL = true;
                    return;
                }
            }
        }
    }

    public List<TextExtraStruct> getTextExtraStructListWithHashTagWithoutListen() {
        Object obj;
        Editable text = getText();
        if (text == null || TextUtils.isEmpty(text.toString())) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (MentionEditText.MentionSpan mentionSpan : getMentionText()) {
            int i = mentionSpan.c;
            if (i == 0 || i == 12) {
                mentionSpan.d.setStart(text.getSpanStart(mentionSpan));
                mentionSpan.d.setEnd(text.getSpanEnd(mentionSpan));
                arrayList.add(mentionSpan.d);
            }
        }
        ArrayList arrayList2 = (ArrayList) LJIILIIL(getText().toString(), getExternalHashTagList());
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C757540Tgr c757540Tgr = (C757540Tgr) it.next();
            TextExtraStruct textExtraStruct = new TextExtraStruct();
            textExtraStruct.setType(1);
            textExtraStruct.setStarAtlasTag(LJIILLIIL(arrayList2.indexOf(c757540Tgr), getMentionText()));
            String tag = c757540Tgr.LIZJ.toLowerCase().replaceAll("#", "");
            textExtraStruct.setHashTagName(tag);
            textExtraStruct.setStart(c757540Tgr.LIZ);
            textExtraStruct.setEnd(c757540Tgr.LIZIZ);
            Intrinsics.checkNotNullParameter(tag, "tag");
            HotSpotInfo hotSpotInfo = (HotSpotInfo) ((LinkedHashMap) C755570Tdg.LIZIZ).get(tag);
            if (hotSpotInfo != null && hotSpotInfo.getSentenceId() != null) {
                textExtraStruct.sentenceId = hotSpotInfo.getSentenceId();
                if (!TextUtils.isEmpty(hotSpotInfo.getSentence())) {
                    textExtraStruct.hotspotText = hotSpotInfo.getSentence();
                }
            }
            String str = c757540Tgr.LIZJ;
            if (str == null) {
                obj = null;
            } else {
                obj = ((HashMap) this.f12635t).get(str);
            }
            if (obj instanceof AVChallenge) {
                AVChallenge aVChallenge = (AVChallenge) obj;
                textExtraStruct.setCid(aVChallenge.cid);
                textExtraStruct.inspireId = aVChallenge.inspireId;
            }
            arrayList.add(textExtraStruct);
        }
        return arrayList;
    }

    public void setAVTextExtraList(List<TextExtraStruct> list) {
        setTextExtraList(list);
    }

    public void setAtDuetColor(int i) {
        this.D = i;
    }

    public void setCreationId(String str) {
        this.v = str;
    }

    public void setHashTagsModule(C769960U2d c769960U2d) {
        this.G = c769960U2d;
    }

    public void setMentionHintSelectCallback(InterfaceC763410TqK interfaceC763410TqK) {
        this.A = interfaceC763410TqK;
    }

    public void setOnContentChangedListener(InterfaceC759020TjF interfaceC759020TjF) {
        this.C = interfaceC759020TjF;
    }

    public void setOnExtraListListener(C0TIG c0tig) {
        this.F = c0tig;
    }

    public void setOnGetTextCallback(InterfaceC763420TqL interfaceC763420TqL) {
        this.B = interfaceC763420TqL;
    }

    public void setVideoType(int i) {
        this.x = i;
    }

    public HashTagMentionEditText(Context context) {
        super(context);
        this.v = "";
        this.E = new HashSet<>();
        this.F = null;
        this.G = null;
        LJFF();
    }

    public void setFixLengthInFront(final int i) {
        if (length() < i) {
            return;
        }
        LJIIJ(new InputFilter(i) { // from class: X.0TqF
            public final int a;

            {
                this.a = i;
            }

            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence source, int i2, int i3, Spanned dest, int i4, int i5) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                if (i4 == i5 && Intrinsics.areEqual(source, "")) {
                    return null;
                }
                if (i4 < this.a && !TextUtils.isEmpty(dest)) {
                    return dest.subSequence(i4, i5);
                }
                return source;
            }
        });
        this.z = new C763400TqJ(this, i);
    }

    public final void LJIIJ(InputFilter inputFilter) {
        if (this.y == null) {
            this.y = new ArrayList();
        }
        ((ArrayList) this.y).add(inputFilter);
        setFilters((InputFilter[]) ((ArrayList) this.y).toArray(new InputFilter[0]));
    }

    public final void LJIIJJI(List<InputFilter> list) {
        if (list == null) {
            return;
        }
        if (this.y == null) {
            this.y = new ArrayList();
        }
        this.y.addAll(list);
        setFilters((InputFilter[]) this.y.toArray(new InputFilter[0]));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.view.MentionEditText, com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherDmtEditText, com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.v.HashTagMentionEditText", "com_ss_android_ugc_aweme_shortvideo_view_HashTagMentionEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static List LJIILJJIL(CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        if (charSequence != null) {
            String str = (String) charSequence;
            str.toString();
            ArrayList arrayList2 = (ArrayList) LJIILIIL(str, null);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C757540Tgr c757540Tgr = (C757540Tgr) it.next();
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                textExtraStruct.setType(1);
                textExtraStruct.setStarAtlasTag(LJIILLIIL(arrayList2.indexOf(c757540Tgr), null));
                textExtraStruct.setHashTagName(c757540Tgr.LIZJ.toLowerCase().replaceAll("#", ""));
                textExtraStruct.setStart(c757540Tgr.LIZ);
                textExtraStruct.setEnd(c757540Tgr.LIZIZ);
                arrayList.add(textExtraStruct);
            }
        }
        return arrayList;
    }

    public static boolean LJIILL(String str) {
        C701360RWh c701360RWh = C701690RXo.LJ().LJFF;
        if (c701360RWh == null) {
            return false;
        }
        String strReplaceAll = str.replaceAll("[@#]", "");
        List<String> list = c701360RWh.LJIIIZ;
        if (!CollectionUtils.isEmpty(list) && list.contains(strReplaceAll)) {
            return true;
        }
        List<TaskMentionedUser> list2 = c701360RWh.LJIIJJI;
        if (!CollectionUtils.isEmpty(list2)) {
            Iterator<TaskMentionedUser> it = list2.iterator();
            while (it.hasNext()) {
                String nickname = it.next().getNickname();
                if (nickname == strReplaceAll || (nickname != null && nickname.equals(strReplaceAll))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(boolean r22) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText.LJIIZILJ(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.view.MentionEditText
    public void setTextExtraList(List<TextExtraStruct> list) throws Resources.NotFoundException {
        int i;
        final HashTagMentionEditText hashTagMentionEditText = this;
        super.setTextExtraList(list);
        Editable text = hashTagMentionEditText.getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            int length = text.length();
            if (CollectionUtils.isEmpty(list)) {
                return;
            }
            for (TextExtraStruct textExtraStruct : list) {
                if (textExtraStruct != null) {
                    if (textExtraStruct.getType() == 1) {
                        if (textExtraStruct.getStart() <= length && textExtraStruct.getEnd() <= length && textExtraStruct.getStart() <= textExtraStruct.getEnd() && textExtraStruct.getStart() >= 0) {
                            if (textExtraStruct.isStarAtlasTag()) {
                                i = hashTagMentionEditText.n;
                            } else {
                                i = hashTagMentionEditText.f12634m;
                            }
                            MentionEditText.MentionSpan mentionSpan = new MentionEditText.MentionSpan(i, text.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd()).toString(), textExtraStruct.getUserId(), textExtraStruct.getType(), textExtraStruct.getAtUserType(), textExtraStruct.getSecUid());
                            mentionSpan.d.setStarAtlasTag(textExtraStruct.isStarAtlasTag());
                            text.setSpan(mentionSpan, textExtraStruct.getStart(), textExtraStruct.getEnd(), 33);
                        }
                    }
                    if (textExtraStruct.getType() == 0 && (!TextUtils.isEmpty(textExtraStruct.getAwemeId()) || textExtraStruct.getSubtype() == 23)) {
                        if (textExtraStruct.getStart() <= length && textExtraStruct.getEnd() <= length && textExtraStruct.getStart() <= textExtraStruct.getEnd()) {
                            if (textExtraStruct.getEnd() < length && text.charAt(textExtraStruct.getEnd()) == 160) {
                                text.replace(textExtraStruct.getEnd(), textExtraStruct.getEnd() + 1, " ");
                            }
                            if (textExtraStruct.getSubtype() != 1 && textExtraStruct.getSubtype() != 23) {
                                if (textExtraStruct.getSubtype() == 9) {
                                    final Context context = hashTagMentionEditText.getContext();
                                    final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(hashTagMentionEditText.getContext().getResources(), R.color.__res_0x7f0601f2);
                                    text.setSpan(new ReplacementSpan(context, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, hashTagMentionEditText) { // from class: X.0Wnq
                                        public final Context a;
                                        public final View b;
                                        public final int c;
                                        public int d;
                                        public final float e;
                                        public final float f;
                                        public final float g;
                                        public final float h;
                                        public final float i;
                                        public String j;

                                        {
                                            Intrinsics.checkNotNullParameter(context, "mContext");
                                            Intrinsics.checkNotNullParameter(hashTagMentionEditText, "mView");
                                            this.a = context;
                                            this.b = hashTagMentionEditText;
                                            this.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                                            this.e = 22.0f;
                                            this.f = 15.0f;
                                            this.g = 17.0f;
                                            this.h = 10.0f;
                                            this.i = 5.0f;
                                            this.j = "";
                                        }

                                        @Override // android.text.style.ReplacementSpan
                                        public final int getSize(Paint paint, CharSequence text2, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                                            String string;
                                            String strRelease;
                                            Intrinsics.checkNotNullParameter(paint, "paint");
                                            Intrinsics.checkNotNullParameter(text2, "text");
                                            int i4 = i2 + 1;
                                            if (i4 >= i3) {
                                                return 0;
                                            }
                                            paint.setTextSize(UIUtils.dip2Px(this.a, this.f));
                                            int iMeasureText = (int) (paint.measureText(text2, i4, i3) + UIUtils.dip2Px(this.a, this.e));
                                            this.d = iMeasureText;
                                            KeyEvent.Callback callback = this.b;
                                            if ((callback instanceof InterfaceC838320Wnr) && iMeasureText >= ((InterfaceC838320Wnr) callback).getHookAtMaxWidth()) {
                                                int hookAtMaxWidth = ((InterfaceC838320Wnr) this.b).getHookAtMaxWidth();
                                                float fDip2Px = UIUtils.dip2Px(this.a, this.e + 2.0f);
                                                if (TextSpanOpt.LIZ()) {
                                                    CharSequence charSequenceSubSequence = text2.toString().subSequence(i4, i3);
                                                    Intrinsics.checkNotNull(charSequenceSubSequence, "null cannot be cast to non-null type kotlin.String");
                                                    string = (String) charSequenceSubSequence;
                                                } else {
                                                    string = text2.subSequence(i4, i3).toString();
                                                }
                                                int iMeasureText2 = (int) (paint.measureText(string) + fDip2Px);
                                                if (hookAtMaxWidth != 0 && iMeasureText2 > hookAtMaxWidth) {
                                                    while (true) {
                                                        strRelease = "…";
                                                        if (string.length() == 1) {
                                                            break;
                                                        }
                                                        string = StringsKt__StringsKt.removeRange((CharSequence) string, string.length() - 1, string.length()).toString();
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append(string);
                                                        sb.append("…");
                                                        if (((int) (paint.measureText(StringBuilderCache.release(sb)) + fDip2Px)) <= hookAtMaxWidth && !Character.isHighSurrogate(string.charAt(string.length() - 1))) {
                                                            StringBuilder sb2 = StringBuilderCache.get();
                                                            sb2.append(string);
                                                            sb2.append("…");
                                                            strRelease = StringBuilderCache.release(sb2);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    strRelease = "";
                                                }
                                                this.j = strRelease;
                                                this.d = (int) (paint.measureText(strRelease) + UIUtils.dip2Px(this.a, this.e));
                                            }
                                            return this.d;
                                        }

                                        @Override // android.text.style.ReplacementSpan
                                        public final void draw(Canvas canvas, CharSequence text2, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
                                            Intrinsics.checkNotNullParameter(canvas, "canvas");
                                            Intrinsics.checkNotNullParameter(text2, "text");
                                            Intrinsics.checkNotNullParameter(paint, "paint");
                                            int i7 = i2 + 1;
                                            if (i7 >= i3) {
                                                return;
                                            }
                                            if (this.d + f > this.b.getWidth()) {
                                                canvas.drawText("…", f, i5, paint);
                                                return;
                                            }
                                            if (text2.length() > i2 && text2.charAt(i2) == 8230) {
                                                canvas.drawText("…", f, i5, paint);
                                                return;
                                            }
                                            paint.setAntiAlias(true);
                                            paint.setTextSize(UIUtils.dip2Px(this.a, this.f));
                                            paint.setColor(this.c);
                                            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                                            float f2 = fontMetrics.ascent;
                                            float f3 = fontMetrics.descent - f2;
                                            float fDip2Px = UIUtils.dip2Px(this.a, this.h);
                                            float f4 = 2;
                                            float fDip2Px2 = UIUtils.dip2Px(this.a, this.i);
                                            Path path = new Path();
                                            float f5 = fDip2Px2 + f;
                                            float f6 = i5;
                                            float f7 = f2 + f6 + ((f3 - fDip2Px) / f4);
                                            path.moveTo(f5, f7);
                                            path.lineTo(f5, f7 + fDip2Px);
                                            path.lineTo(f5 + (0.86f * fDip2Px), f7 + (fDip2Px / f4));
                                            path.close();
                                            canvas.drawPath(path, paint);
                                            if (TextUtils.isEmpty(this.j)) {
                                                canvas.drawText(text2, i7, i3, f + UIUtils.dip2Px(this.a, this.g), f6, paint);
                                            } else {
                                                canvas.drawText(this.j, f + UIUtils.dip2Px(this.a, this.g), f6, paint);
                                            }
                                        }
                                    }, textExtraStruct.getStart(), textExtraStruct.getEnd(), 33);
                                }
                            } else {
                                final Context context2 = hashTagMentionEditText.getContext();
                                final int i2 = hashTagMentionEditText.D;
                                text.setSpan(new ReplacementSpan(context2, i2, hashTagMentionEditText) { // from class: X.0Wnq
                                    public final Context a;
                                    public final View b;
                                    public final int c;
                                    public int d;
                                    public final float e;
                                    public final float f;
                                    public final float g;
                                    public final float h;
                                    public final float i;
                                    public String j;

                                    {
                                        Intrinsics.checkNotNullParameter(context2, "mContext");
                                        Intrinsics.checkNotNullParameter(hashTagMentionEditText, "mView");
                                        this.a = context2;
                                        this.b = hashTagMentionEditText;
                                        this.c = i2;
                                        this.e = 22.0f;
                                        this.f = 15.0f;
                                        this.g = 17.0f;
                                        this.h = 10.0f;
                                        this.i = 5.0f;
                                        this.j = "";
                                    }

                                    @Override // android.text.style.ReplacementSpan
                                    public final int getSize(Paint paint, CharSequence text2, int i22, int i3, Paint.FontMetricsInt fontMetricsInt) {
                                        String string;
                                        String strRelease;
                                        Intrinsics.checkNotNullParameter(paint, "paint");
                                        Intrinsics.checkNotNullParameter(text2, "text");
                                        int i4 = i22 + 1;
                                        if (i4 >= i3) {
                                            return 0;
                                        }
                                        paint.setTextSize(UIUtils.dip2Px(this.a, this.f));
                                        int iMeasureText = (int) (paint.measureText(text2, i4, i3) + UIUtils.dip2Px(this.a, this.e));
                                        this.d = iMeasureText;
                                        KeyEvent.Callback callback = this.b;
                                        if ((callback instanceof InterfaceC838320Wnr) && iMeasureText >= ((InterfaceC838320Wnr) callback).getHookAtMaxWidth()) {
                                            int hookAtMaxWidth = ((InterfaceC838320Wnr) this.b).getHookAtMaxWidth();
                                            float fDip2Px = UIUtils.dip2Px(this.a, this.e + 2.0f);
                                            if (TextSpanOpt.LIZ()) {
                                                CharSequence charSequenceSubSequence = text2.toString().subSequence(i4, i3);
                                                Intrinsics.checkNotNull(charSequenceSubSequence, "null cannot be cast to non-null type kotlin.String");
                                                string = (String) charSequenceSubSequence;
                                            } else {
                                                string = text2.subSequence(i4, i3).toString();
                                            }
                                            int iMeasureText2 = (int) (paint.measureText(string) + fDip2Px);
                                            if (hookAtMaxWidth != 0 && iMeasureText2 > hookAtMaxWidth) {
                                                while (true) {
                                                    strRelease = "…";
                                                    if (string.length() == 1) {
                                                        break;
                                                    }
                                                    string = StringsKt__StringsKt.removeRange((CharSequence) string, string.length() - 1, string.length()).toString();
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append(string);
                                                    sb.append("…");
                                                    if (((int) (paint.measureText(StringBuilderCache.release(sb)) + fDip2Px)) <= hookAtMaxWidth && !Character.isHighSurrogate(string.charAt(string.length() - 1))) {
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append(string);
                                                        sb2.append("…");
                                                        strRelease = StringBuilderCache.release(sb2);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                strRelease = "";
                                            }
                                            this.j = strRelease;
                                            this.d = (int) (paint.measureText(strRelease) + UIUtils.dip2Px(this.a, this.e));
                                        }
                                        return this.d;
                                    }

                                    @Override // android.text.style.ReplacementSpan
                                    public final void draw(Canvas canvas, CharSequence text2, int i22, int i3, float f, int i4, int i5, int i6, Paint paint) {
                                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                                        Intrinsics.checkNotNullParameter(text2, "text");
                                        Intrinsics.checkNotNullParameter(paint, "paint");
                                        int i7 = i22 + 1;
                                        if (i7 >= i3) {
                                            return;
                                        }
                                        if (this.d + f > this.b.getWidth()) {
                                            canvas.drawText("…", f, i5, paint);
                                            return;
                                        }
                                        if (text2.length() > i22 && text2.charAt(i22) == 8230) {
                                            canvas.drawText("…", f, i5, paint);
                                            return;
                                        }
                                        paint.setAntiAlias(true);
                                        paint.setTextSize(UIUtils.dip2Px(this.a, this.f));
                                        paint.setColor(this.c);
                                        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                                        float f2 = fontMetrics.ascent;
                                        float f3 = fontMetrics.descent - f2;
                                        float fDip2Px = UIUtils.dip2Px(this.a, this.h);
                                        float f4 = 2;
                                        float fDip2Px2 = UIUtils.dip2Px(this.a, this.i);
                                        Path path = new Path();
                                        float f5 = fDip2Px2 + f;
                                        float f6 = i5;
                                        float f7 = f2 + f6 + ((f3 - fDip2Px) / f4);
                                        path.moveTo(f5, f7);
                                        path.lineTo(f5, f7 + fDip2Px);
                                        path.lineTo(f5 + (0.86f * fDip2Px), f7 + (fDip2Px / f4));
                                        path.close();
                                        canvas.drawPath(path, paint);
                                        if (TextUtils.isEmpty(this.j)) {
                                            canvas.drawText(text2, i7, i3, f + UIUtils.dip2Px(this.a, this.g), f6, paint);
                                        } else {
                                            canvas.drawText(this.j, f + UIUtils.dip2Px(this.a, this.g), f6, paint);
                                        }
                                    }
                                }, textExtraStruct.getStart(), textExtraStruct.getEnd(), 33);
                            }
                        }
                    }
                    if (textExtraStruct.getType() == 0 && (textExtraStruct.getSubtype() == 2 || textExtraStruct.getSubtype() == 5)) {
                        if (textExtraStruct.getStart() <= length && textExtraStruct.getEnd() <= length && textExtraStruct.getStart() <= textExtraStruct.getEnd()) {
                            if (textExtraStruct.getEnd() < length && text.charAt(textExtraStruct.getEnd()) == 160) {
                                text.replace(textExtraStruct.getEnd(), textExtraStruct.getEnd() + 1, " ");
                            }
                            C763390TqI c763390TqI = new C763390TqI();
                            c763390TqI.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(hashTagMentionEditText.getContext().getResources(), R.color.__res_0x7f0600fd);
                            c763390TqI.LIZIZ = 15.0f;
                            c763390TqI.LIZJ = 15.0f;
                            c763390TqI.LIZLLL = 22.0f;
                            c763390TqI.LJ = 16.0f;
                            c763390TqI.LJFF = 1.0f;
                            HookCommentSpan hookCommentSpan = new HookCommentSpan(hashTagMentionEditText.getContext(), hashTagMentionEditText, c763390TqI);
                            if (textExtraStruct.getSubtype() == 2) {
                                hookCommentSpan.n = BitmapFactory.decodeResource(hashTagMentionEditText.getContext().getResources(), R.drawable.__res_0x7f0806b8);
                            } else {
                                hookCommentSpan.n = BitmapFactory.decodeResource(hashTagMentionEditText.getContext().getResources(), R.drawable.__res_0x7f0806b9);
                            }
                            text.setSpan(hookCommentSpan, textExtraStruct.getStart(), textExtraStruct.getEnd(), 33);
                        }
                    }
                    if (textExtraStruct.getType() == 12 && textExtraStruct.hotspotText != null && textExtraStruct.sentenceId != null) {
                        text.delete(textExtraStruct.getStart(), textExtraStruct.getEnd());
                        hashTagMentionEditText = hashTagMentionEditText;
                        C763450TqO.LIZIZ(hashTagMentionEditText, textExtraStruct.hotspotText, textExtraStruct.sentenceId, null, textExtraStruct.getStart(), false);
                    }
                }
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.w = View.MeasureSpec.getSize(i);
        super.onMeasure(i, i2);
    }

    public static boolean LJIILLIIL(int i, MentionEditText.MentionSpan[] mentionSpanArr) {
        if (mentionSpanArr != null && i >= 0 && i < mentionSpanArr.length) {
            return mentionSpanArr[i].d.isStarAtlasTag();
        }
        return false;
    }

    public HashTagMentionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.v = "";
        this.E = new HashSet<>();
        this.F = null;
        this.G = null;
        LJFF();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.view.MentionEditText
    public final void LJII(MentionEditText.MentionSpan mentionSpan, C763430TqM c763430TqM) {
        if (!TextUtils.isEmpty(mentionSpan.b) && !this.E.contains(mentionSpan.b)) {
            if (getExternalHashTagList().contains(mentionSpan.b) || LJIILL(mentionSpan.b)) {
                ((ArrayList) this.r).add(c763430TqM);
            }
        }
    }

    public final void LJIJ(int i, int i2) {
        if (i >= i2 || getText() == null) {
            return;
        }
        for (MentionEditText.MentionSpan mentionSpan : (MentionEditText.MentionSpan[]) getText().getSpans(i, i2, MentionEditText.MentionSpan.class)) {
            getText().removeSpan(mentionSpan);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0013 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<X.C757540Tgr> LJIILIIL(java.lang.String r11, java.util.Set<java.lang.String> r12) {
        /*
            java.util.TreeSet r9 = new java.util.TreeSet
            X.0TqH r0 = new X.0TqH
            r0.<init>()
            r9.<init>(r0)
            java.util.ArrayList r0 = X.C763440TqN.LIZIZ(r11)
            java.util.Iterator r6 = r0.iterator()
            r1 = 0
        L13:
            boolean r0 = r6.hasNext()
            r5 = 1
            if (r0 == 0) goto L50
            java.lang.Object r4 = r6.next()
            java.lang.String r4 = (java.lang.String) r4
            int r3 = r11.indexOf(r4, r1)
            if (r3 < 0) goto L13
            if (r12 == 0) goto L4e
            java.util.Iterator r2 = r12.iterator()
        L2c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r2.next()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r11.indexOf(r0, r1)
            if (r3 != r0) goto L2c
        L3e:
            int r1 = r4.length()
            int r1 = r1 + r3
            if (r5 != 0) goto L13
            X.0Tgr r0 = new X.0Tgr
            r0.<init>(r4, r3, r1)
            r9.add(r0)
            goto L13
        L4e:
            r5 = 0
            goto L3e
        L50:
            if (r12 == 0) goto Lac
            java.util.Iterator r10 = r12.iterator()
        L56:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r8 = r10.next()
            java.lang.String r8 = (java.lang.String) r8
            r6 = 0
        L63:
            int r7 = r11.indexOf(r8, r6)
            if (r7 < 0) goto L56
            int r6 = r8.length()
            int r6 = r6 + r7
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r9.iterator()
            r3 = 1
        L78:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r2 = r4.next()
            X.0Tgr r2 = (X.C757540Tgr) r2
            int r1 = r2.LIZIZ
            if (r1 < r7) goto L78
            int r0 = r2.LIZ
            if (r0 > r6) goto L9c
            if (r0 != r7) goto L94
            if (r1 >= r6) goto L9a
            r5.add(r2)
            goto L78
        L94:
            if (r0 <= r7) goto L9a
            r5.add(r2)
            goto L78
        L9a:
            r3 = 0
            goto L78
        L9c:
            r9.removeAll(r5)
            if (r3 == 0) goto La9
            X.0Tgr r0 = new X.0Tgr
            r0.<init>(r8, r7, r6)
            r9.add(r0)
        La9:
            if (r7 >= r6) goto L56
            goto L63
        Lac:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r9)
            int r0 = r1.size()
            X.C0TYL.LIZ = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText.LJIILIIL(java.lang.String, java.util.Set):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a A[EDGE_INSN: B:53:0x008a->B:31:0x008a BREAK  A[LOOP:1: B:40:0x00a4->B:56:0x00a4], SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.shortvideo.view.MentionEditText, android.widget.TextView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSelectionChanged(int r7, int r8) {
        /*
            r6 = this;
            super.onSelectionChanged(r7, r8)
            X.0TqJ r2 = r6.z
            if (r2 == 0) goto L11
            if (r7 != 0) goto L18
            com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText r0 = r2.LIZJ
            int r0 = r0.length()
            if (r8 != r0) goto L18
        L11:
            android.text.Editable r0 = r6.getText()
            if (r0 != 0) goto L27
            return
        L18:
            int r0 = r2.LIZIZ
            if (r7 >= r0) goto L24
            com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText r1 = r2.LIZJ
            int r0 = r2.LIZ
            r1.setSelection(r0)
            goto L11
        L24:
            r2.LIZ = r7
            goto L11
        L27:
            if (r7 < 0) goto L8a
            if (r8 < 0) goto L8a
            if (r7 >= r8) goto L8a
            android.text.Editable r0 = r6.getText()
            java.lang.CharSequence r0 = r0.subSequence(r7, r8)
            java.lang.String r5 = r0.toString()
            X.0RXo r0 = X.C701690RXo.LJ()
            X.0RWh r4 = r0.LJFF
            if (r4 == 0) goto L8a
            java.util.List<com.ss.android.ugc.aweme.discover.model.TaskMentionedUser> r0 = r4.LJIIJJI
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            r3 = 1
            java.lang.String r2 = "show_task_activity_warn_toast"
            if (r0 != 0) goto L92
            boolean r0 = r4.LJIIL
            if (r0 != 0) goto L92
            java.util.List<com.ss.android.ugc.aweme.discover.model.TaskMentionedUser> r0 = r4.LJIIJJI
            java.util.Iterator r1 = r0.iterator()
        L56:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.discover.model.TaskMentionedUser r0 = (com.ss.android.ugc.aweme.discover.model.TaskMentionedUser) r0
            java.lang.String r0 = r0.getNickname()
            boolean r0 = r5.contains(r0)
            if (r0 == 0) goto L56
            java.lang.String r0 = "@"
            boolean r0 = r5.startsWith(r0)
            if (r0 == 0) goto L56
            android.content.Context r1 = X.C765500Tth.LIZIZ()
            r0 = 2131845465(0x7f116159, float:1.9324352E38)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r0, r1)
            Y.AObjectS309S0100000_18 r1 = new Y.AObjectS309S0100000_18
            r0 = 36
            r1.<init>(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r2, r1)
            r4.LJIIL = r3
        L8a:
            X.0TqK r0 = r6.A
            if (r0 == 0) goto L91
            r0.LIZ(r7, r8)
        L91:
            return
        L92:
            java.util.List<java.lang.String> r0 = r4.LJIIIZ
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto L8a
            boolean r0 = r4.LJIIJ
            if (r0 != 0) goto L8a
            java.util.List<java.lang.String> r0 = r4.LJIIIZ
            java.util.Iterator r1 = r0.iterator()
        La4:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r5.contains(r0)
            if (r0 == 0) goto La4
            java.lang.String r0 = "#"
            boolean r0 = r5.startsWith(r0)
            if (r0 == 0) goto La4
            android.content.Context r1 = X.C765500Tth.LIZIZ()
            r0 = 2131845454(0x7f11614e, float:1.932433E38)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r0, r1)
            Y.AObjectS309S0100000_18 r1 = new Y.AObjectS309S0100000_18
            r0 = 37
            r1.<init>(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r2, r1)
            r4.LJIIJ = r3
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText.onSelectionChanged(int, int):void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.view.MentionEditText, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String string;
        super.onTextChanged(charSequence, i, i2, i3);
        if (i2 > 0 && i3 == 0) {
            ICommerceMaterialService iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin = CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
            if (charSequence == null) {
                string = "";
            } else {
                string = charSequence.toString();
            }
            for (String str : getExternalHashTagList()) {
                if (!string.contains(str)) {
                    this.E.add(str);
                    if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin != null) {
                        iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin.onMaterialChangedByUser(CommerceMaterialType.CHALLENGE_NAME, "");
                    }
                }
            }
            C701360RWh c701360RWh = C701690RXo.LJ().LJFF;
            if (c701360RWh != null) {
                if (!CollectionUtils.isEmpty(c701360RWh.LJIIIZ)) {
                    for (String str2 : c701360RWh.LJIIIZ) {
                        if (!string.contains(str2)) {
                            HashSet<String> hashSet = this.E;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("#");
                            sb.append(str2);
                            hashSet.add(StringBuilderCache.release(sb));
                            if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin != null) {
                                iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin.onMaterialChangedByUser(CommerceMaterialType.CHALLENGE_NAME, "");
                            }
                        }
                    }
                }
                if (!CollectionUtils.isEmpty(c701360RWh.LJIIJJI)) {
                    for (TaskMentionedUser taskMentionedUser : c701360RWh.LJIIJJI) {
                        if (!string.contains(taskMentionedUser.getNickname())) {
                            HashSet<String> hashSet2 = this.E;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("@");
                            sb2.append(taskMentionedUser.getNickname());
                            hashSet2.add(StringBuilderCache.release(sb2));
                            if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin != null) {
                                iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin.onMaterialChangedByUser(CommerceMaterialType.MENTION_USER, "");
                            }
                        }
                    }
                }
            }
        }
    }
}
