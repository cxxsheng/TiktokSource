package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.title;

import X.AbstractC2204171B8i;
import X.C1699130uCy;
import X.C2204521B9r;
import X.C2205211BCi;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.exp.C2TitleOpt;
import com.ss.android.ugc.aweme.c2page.common.exp.C2TitleOptConfig;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.title.TitleViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.service.MixInternalService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class TitlePresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 207));

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        int i;
        IBaseUser owner;
        String nickName;
        int i2;
        IPreviewExposeData exposeData;
        String previewIntro;
        TitleViewModel titleViewModel;
        Integer numValueOf;
        boolean zContains$default;
        boolean zContains$default2;
        boolean z;
        int iIntValue;
        int lineEnd;
        String desc;
        IPreviewExposeData exposeData2;
        int i3;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final DuxTextView duxTextView = (DuxTextView) findViewById(R.id.cxk);
        String title = null;
        if (duxTextView != null) {
            Function1<Aweme, String> function1LIZ = getPageContext().getArguments().LIZIZ.LJFF.LIZJ.LIZ(getCardContext().j);
            if (function1LIZ != null) {
                desc = function1LIZ.invoke(aweme);
            } else if (C2204521B9r.LJ(aweme)) {
                IRoom liveRoom = aweme.getLiveRoom();
                if (liveRoom == null || (exposeData2 = liveRoom.getExposeData()) == null || (desc = exposeData2.getPreviewIntro()) == null) {
                    IRoom liveRoom2 = aweme.getLiveRoom();
                    if (liveRoom2 != null) {
                        desc = liveRoom2.getTitle();
                    } else {
                        desc = null;
                    }
                }
            } else {
                desc = aweme.previewTitle;
                if (desc == null) {
                    desc = aweme.getDesc();
                }
            }
            C2TitleOpt.LIZ.getClass();
            if (((C2TitleOptConfig) C2TitleOpt.LIZJ.getValue()).getEnableTypesettingOpt()) {
                if (desc != null) {
                    desc = new Regex("([a-zA-Z]+)([“\"+\\-=(（【「{<《\\[]+)").replace(desc, AFLambdaS364S0000000_11.get$arr$(73));
                } else {
                    desc = null;
                }
            }
            duxTextView.setText(desc);
            CharSequence text = duxTextView.getText();
            if (text != null && text.length() != 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            duxTextView.setVisibility(i3);
        }
        C2TitleOpt c2TitleOpt = C2TitleOpt.LIZ;
        String eventType = getPageContext().getArguments().LJ.getValue();
        c2TitleOpt.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Lazy lazy = C2TitleOpt.LIZJ;
        if ((!((C2TitleOptConfig) lazy.getValue()).getEnableRemoveCollectInfo() || ((C2TitleOptConfig) lazy.getValue()).getKeepCollectInfoWhiteList().contains(eventType)) && C1699130uCy.LJIIIIZZ(aweme)) {
            MixInternalService.LJIIIIZZ().LIZ(aweme, duxTextView, true);
        }
        if (duxTextView != null) {
            if (ViewCompat.isLaidOut(duxTextView) && !duxTextView.isLayoutRequested()) {
                int lineCount = duxTextView.getLineCount();
                Integer numValueOf2 = Integer.valueOf(lineCount);
                if (numValueOf2.intValue() >= 1) {
                    numValueOf2.intValue();
                    Layout layout = duxTextView.getLayout();
                    if (layout != null) {
                        lineEnd = layout.getLineEnd(lineCount - 1);
                    } else {
                        lineEnd = 0;
                    }
                    numValueOf = Integer.valueOf(lineEnd);
                } else {
                    numValueOf = null;
                }
                CharSequence text2 = duxTextView.getText();
                if (text2 != null) {
                    zContains$default = StringsKt__StringsKt.contains$default(text2, (CharSequence) "#", false, 2, (Object) null);
                } else {
                    zContains$default = false;
                }
                CharSequence text3 = duxTextView.getText();
                if (text3 != null) {
                    zContains$default2 = StringsKt__StringsKt.contains$default(text3, (CharSequence) "@", false, 2, (Object) null);
                } else {
                    zContains$default2 = false;
                }
                Layout layout2 = duxTextView.getLayout();
                if (layout2 != null && layout2.getEllipsisCount(lineCount - 1) > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                getCardContext().LIZLLL(new C2205211BCi(iIntValue, lineCount, zContains$default, zContains$default2, z));
                TitleViewModel titleViewModel2 = (TitleViewModel) this.a.getValue();
                if (titleViewModel2 != null) {
                    titleViewModel2.Yk1(getCardContext());
                }
            } else {
                duxTextView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1B9m
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                        boolean z2;
                        Integer numValueOf3;
                        boolean zContains$default3;
                        boolean zContains$default4;
                        boolean z3;
                        int lineEnd2;
                        view.removeOnLayoutChangeListener(this);
                        int lineCount2 = duxTextView.getLineCount();
                        Integer numValueOf4 = Integer.valueOf(lineCount2);
                        int iIntValue2 = 0;
                        if (numValueOf4.intValue() >= 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            numValueOf4.intValue();
                            Layout layout3 = duxTextView.getLayout();
                            if (layout3 != null) {
                                lineEnd2 = layout3.getLineEnd(lineCount2 - 1);
                            } else {
                                lineEnd2 = 0;
                            }
                            numValueOf3 = Integer.valueOf(lineEnd2);
                        } else {
                            numValueOf3 = null;
                        }
                        CharSequence text4 = duxTextView.getText();
                        if (text4 != null) {
                            zContains$default3 = StringsKt__StringsKt.contains$default(text4, (CharSequence) "#", false, 2, (Object) null);
                        } else {
                            zContains$default3 = false;
                        }
                        CharSequence text5 = duxTextView.getText();
                        if (text5 != null) {
                            zContains$default4 = StringsKt__StringsKt.contains$default(text5, (CharSequence) "@", false, 2, (Object) null);
                        } else {
                            zContains$default4 = false;
                        }
                        Layout layout4 = duxTextView.getLayout();
                        if (layout4 != null && layout4.getEllipsisCount(lineCount2 - 1) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (numValueOf3 != null) {
                            iIntValue2 = numValueOf3.intValue();
                        }
                        this.getCardContext().LIZLLL(new C2205211BCi(iIntValue2, lineCount2, zContains$default3, zContains$default4, z3));
                        TitleViewModel titleViewModel3 = (TitleViewModel) this.a.getValue();
                        if (titleViewModel3 != null) {
                            titleViewModel3.Yk1(this.getCardContext());
                        }
                    }
                });
            }
            if (duxTextView.getVisibility() == 8 && (titleViewModel = (TitleViewModel) this.a.getValue()) != null) {
                titleViewModel.Yk1(getCardContext());
            }
        }
        if (!C2204521B9r.LIZLLL(this)) {
            String strRelease = "";
            if (C2204521B9r.LJ(aweme)) {
                AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.cxk);
                new Ref.ObjectRef();
                IRoom liveRoom3 = aweme.getLiveRoom();
                if (liveRoom3 != null && (exposeData = liveRoom3.getExposeData()) != null && (previewIntro = exposeData.getPreviewIntro()) != null) {
                    title = previewIntro;
                } else {
                    IRoom liveRoom4 = aweme.getLiveRoom();
                    if (liveRoom4 != null) {
                        title = liveRoom4.getTitle();
                    }
                }
                if (appCompatTextView != null) {
                    if (title == null || title.length() == 0) {
                        IRoom liveRoom5 = aweme.getLiveRoom();
                        if (liveRoom5 != null && (owner = liveRoom5.getOwner()) != null && (nickName = owner.getNickName()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(nickName);
                            sb.append("开播了");
                            String strRelease2 = StringBuilderCache.release(sb);
                            if (strRelease2 != null) {
                                strRelease = strRelease2;
                            }
                        }
                        appCompatTextView.setText(strRelease);
                    }
                    CharSequence text4 = appCompatTextView.getText();
                    if (text4 != null && text4.length() != 0) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    appCompatTextView.setVisibility(i2);
                }
            } else {
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) findViewById(R.id.cxk);
                if (appCompatTextView2 != null) {
                    String desc2 = aweme.previewTitle;
                    if ((desc2 == null && (desc2 = aweme.getDesc()) == null) || desc2.length() == 0) {
                        User author = aweme.getAuthor();
                        if (author != null) {
                            String strLIZIZ = UserNameUtils.LIZIZ(author, "");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strLIZIZ);
                            sb2.append("发布的作品");
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        appCompatTextView2.setText(strRelease);
                    }
                    CharSequence text5 = appCompatTextView2.getText();
                    if (text5 != null && text5.length() != 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    appCompatTextView2.setVisibility(i);
                }
            }
        }
        int i4 = getCardContext().LJ().LJFF.LIZ;
        if (duxTextView != null) {
            duxTextView.setMaxLines(i4);
        }
        if (i4 == 0 && duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        if (getCardConfig().LJFF.LIZIZ) {
            if (duxTextView != null) {
                duxTextView.setLines(i4);
            }
        } else {
            TextView textView = (TextView) findViewById(R.id.cxk);
            if (textView != null) {
                textView.setMinLines(0);
                textView.getVisibility();
            }
        }
        int titleFontWeight = ((C2TitleOptConfig) lazy.getValue()).getTitleFontWeight();
        if (titleFontWeight > 0 && duxTextView != null && Build.VERSION.SDK_INT >= 28) {
            try {
                Typeface typeface = duxTextView.getPaint().getTypeface();
                Intrinsics.checkNotNullExpressionValue(typeface, "getTypeface(...)");
                duxTextView.getPaint().setTypeface(Typeface.create(typeface, titleFontWeight, false));
                duxTextView.postInvalidate();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2p.im.new8.car.ba.tit1.TitlePresenter", "setWeightOrBold", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
