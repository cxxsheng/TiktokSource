package com.ss.android.ugc.aweme.comment.adapter.vh.components.spans;

import X.C1042090d7E;
import X.C1042100d7F;
import X.C1110204Ft;
import X.C2293861Ejl;
import X.C292180BQn;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.spans.CommentCustomRichSpanDelegate;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.social.at.CommonTextExtraFilter;
import com.ss.android.ugc.aweme.view.CommentTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class CommentCustomRichSpanDelegate implements ICommentSpanDelegate {
    public static volatile CommentCustomRichSpanDelegate LIZ;

    public static CommentCustomRichSpanDelegate LJI() {
        if (LIZ == null) {
            synchronized (CommentCustomRichSpanDelegate.class) {
                if (LIZ == null) {
                    LIZ = new CommentCustomRichSpanDelegate();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZIZ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final int type() {
        return 14;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZJ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
        TextExtraStruct textExtraStruct = param.LIZJ;
        if (textExtraStruct == null) {
            return;
        }
        LJIIIZ(param, textExtraStruct, param.LIZLLL);
    }

    public static int LJII(TextExtraStruct textExtraStruct) {
        boolean z;
        if (Integer.valueOf(textExtraStruct.getCustomizeIconLength()) != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (textExtraStruct.getCustomizeIconLength() <= 0) {
                return UnitUtils.dp2px(10.0d);
            }
            if (textExtraStruct.getCustomizeIconLength() > 16) {
                return UnitUtils.dp2px(16.0d);
            }
            return UnitUtils.dp2px(textExtraStruct.getCustomizeIconLength());
        }
        return UnitUtils.dp2px(10.0d);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZLLL(C1042100d7F c1042100d7F, MotionEvent motionEvent) {
        C1042090d7E.LIZIZ(c1042100d7F, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJFF(final C1042100d7F param, final List<? extends TextExtraStruct> structs) {
        String customizeRichText;
        int length;
        int iIndexOf$default;
        int length2;
        final Context context;
        String customizeIconUrlLight;
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(structs, "structs");
        Iterator it = ((ArrayList) structs).iterator();
        while (it.hasNext()) {
            final TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
            if (textExtraStruct.getType() == 14 && (customizeRichText = textExtraStruct.getCustomizeRichText()) != null && customizeRichText.length() != 0) {
                final String str = param.LIZLLL;
                textExtraStruct.setCustomSpan(null);
                if (textExtraStruct.getStart() >= 0) {
                    int end = textExtraStruct.getEnd();
                    if (str != null) {
                        length = str.length();
                    } else {
                        length = 0;
                    }
                    if (end <= length && textExtraStruct.getStart() <= textExtraStruct.getEnd()) {
                        CharSequence charSequence = "";
                        if (str != null) {
                            String customizeRichText2 = textExtraStruct.getCustomizeRichText();
                            if (customizeRichText2 == null) {
                                customizeRichText2 = "";
                            }
                            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, customizeRichText2, 0, false, 6, (Object) null);
                        } else {
                            iIndexOf$default = 0;
                        }
                        int length3 = textExtraStruct.getCustomizeRichText().length() + iIndexOf$default;
                        if (iIndexOf$default >= 0) {
                            if (str != null) {
                                length2 = str.length();
                            } else {
                                length2 = 0;
                            }
                            if (length3 <= length2 && iIndexOf$default <= length3) {
                                if (str != null && (charSequenceSubSequence = str.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd())) != null) {
                                    charSequence = charSequenceSubSequence;
                                }
                                if (!charSequence.equals(textExtraStruct.getCustomizeRichText())) {
                                    textExtraStruct.setStart(iIndexOf$default);
                                    textExtraStruct.setEnd(length3);
                                }
                                final boolean z = param.LJIIJ;
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                CommentTextView commentTextView = param.LIZIZ;
                                if (commentTextView != null && (context = commentTextView.getContext()) != null) {
                                    if (z) {
                                        customizeIconUrlLight = textExtraStruct.getCustomizeIconUrlDark();
                                    } else {
                                        customizeIconUrlLight = textExtraStruct.getCustomizeIconUrlLight();
                                    }
                                    if (textExtraStruct.getCustomizeCanHideIcon()) {
                                        textExtraStruct.setCustomSpan(new ClickableSpan() { // from class: X.0d79
                                            @Override // android.text.style.ClickableSpan
                                            public final void onClick(View widget) {
                                                Intrinsics.checkNotNullParameter(widget, "widget");
                                                CommentCustomRichSpanDelegate commentCustomRichSpanDelegate = this.a;
                                                C1042100d7F c1042100d7F = param;
                                                TextExtraStruct textExtraStruct2 = textExtraStruct;
                                                String str2 = str;
                                                commentCustomRichSpanDelegate.getClass();
                                                CommentCustomRichSpanDelegate.LJIIIZ(c1042100d7F, textExtraStruct2, str2);
                                            }

                                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                            public final void updateDrawState(TextPaint ds) {
                                                Intrinsics.checkNotNullParameter(ds, "ds");
                                                CommentCustomRichSpanDelegate commentCustomRichSpanDelegate = this.a;
                                                Context context2 = context;
                                                TextExtraStruct textExtraStruct2 = textExtraStruct;
                                                boolean z2 = z;
                                                commentCustomRichSpanDelegate.getClass();
                                                ds.setColor(CommentCustomRichSpanDelegate.LJIIIIZZ(context2, textExtraStruct2, z2));
                                            }
                                        });
                                        CommentTextView commentTextView2 = param.LIZIZ;
                                        if (commentTextView2 != null) {
                                            commentTextView2.setOutSetSpanColor(LJIIIIZZ(context, textExtraStruct, z));
                                        }
                                    } else if (customizeIconUrlLight != null && customizeIconUrlLight.length() != 0) {
                                        String imageFilePath = FrescoHelper.getImageFilePath(customizeIconUrlLight);
                                        if (imageFilePath != null && imageFilePath.length() != 0) {
                                            String imageFilePath2 = FrescoHelper.getImageFilePath(customizeIconUrlLight);
                                            Intrinsics.checkNotNullExpressionValue(imageFilePath2, "getImageFilePath(...)");
                                            LJIIJ(context, C2293861Ejl.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imageFilePath2)), textExtraStruct, z);
                                        } else {
                                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(customizeIconUrlLight);
                                            lightenImageRequestBuilderLoad.with(context);
                                            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0d78
                                                /* JADX WARN: Type inference failed for: r0v0, types: [T, android.graphics.drawable.Drawable] */
                                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                                public final void onCompleted(Bitmap bitmap) {
                                                    objectRef.element = C2293861Ejl.LIZ(bitmap);
                                                    CommentCustomRichSpanDelegate commentCustomRichSpanDelegate = this;
                                                    Context context2 = context;
                                                    Drawable drawable = objectRef.element;
                                                    TextExtraStruct textExtraStruct2 = textExtraStruct;
                                                    boolean z2 = z;
                                                    commentCustomRichSpanDelegate.getClass();
                                                    CommentCustomRichSpanDelegate.LJIIJ(context2, drawable, textExtraStruct2, z2);
                                                    CommentTextView commentTextView3 = param.LIZIZ;
                                                    if (commentTextView3 != null) {
                                                        List<TextExtraStruct> list = structs;
                                                        CommentDependService.Companion.getClass();
                                                        commentTextView3.setTextExtraList(list, new CommonTextExtraFilter(CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).isChallengeToHashTag()));
                                                    }
                                                }

                                                /* JADX WARN: Type inference failed for: r0v1, types: [T, android.graphics.drawable.Drawable] */
                                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                                public final void onFailed(Throwable th) {
                                                    objectRef.element = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082d65);
                                                    CommentCustomRichSpanDelegate commentCustomRichSpanDelegate = this;
                                                    Context context2 = context;
                                                    Drawable drawable = objectRef.element;
                                                    TextExtraStruct textExtraStruct2 = textExtraStruct;
                                                    boolean z2 = z;
                                                    commentCustomRichSpanDelegate.getClass();
                                                    CommentCustomRichSpanDelegate.LJIIJ(context2, drawable, textExtraStruct2, z2);
                                                }
                                            });
                                        }
                                    } else {
                                        LJIIJ(context, ContextCompat.getDrawable(context, R.drawable.__res_0x7f082d65), textExtraStruct, z);
                                    }
                                }
                            }
                        }
                        textExtraStruct.setClickable(false);
                    }
                }
                textExtraStruct.setClickable(false);
            }
        }
    }

    public static void LJIIIZ(C1042100d7F c1042100d7F, TextExtraStruct textExtraStruct, String str) {
        Context context;
        if (textExtraStruct == null) {
            return;
        }
        String link = textExtraStruct.getLink();
        CommentTextView commentTextView = c1042100d7F.LIZIZ;
        if (commentTextView != null && (context = commentTextView.getContext()) != null) {
            SmartRouter.buildRoute(context, link).open();
            c1042100d7F.LJIILJJIL.invoke(String.valueOf(textExtraStruct.getType()), link, textExtraStruct, str);
        }
    }

    public static int LJIIIIZZ(Context context, TextExtraStruct textExtraStruct, boolean z) {
        if (z) {
            String customizeTextColorDark = textExtraStruct.getCustomizeTextColorDark();
            if (customizeTextColorDark != null && customizeTextColorDark.length() != 0 && C292180BQn.LIZ(textExtraStruct.getCustomizeTextColorDark()) != -1) {
                return C292180BQn.LIZ(textExtraStruct.getCustomizeTextColorDark());
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.Secondary);
        }
        String customizeTextColorLight = textExtraStruct.getCustomizeTextColorLight();
        if (customizeTextColorLight != null && customizeTextColorLight.length() != 0 && C292180BQn.LIZ(textExtraStruct.getCustomizeTextColorLight()) != -1) {
            return C292180BQn.LIZ(textExtraStruct.getCustomizeTextColorLight());
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f4);
    }

    public static void LJIIJ(Context context, Drawable drawable, TextExtraStruct textExtraStruct, boolean z) {
        Drawable drawableMutate;
        int customizeIconVerticalPosition;
        if (drawable != null) {
            drawable.setBounds(0, 0, LJII(textExtraStruct), LJII(textExtraStruct));
            DrawableCompat.wrap(drawable);
            drawableMutate = drawable.mutate();
        } else {
            drawableMutate = null;
        }
        int customizeIconHorizontalPosition = 1;
        if (drawableMutate != null) {
            if (z) {
                String customizeIconUrlDark = textExtraStruct.getCustomizeIconUrlDark();
                if (customizeIconUrlDark == null || customizeIconUrlDark.length() == 0) {
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.Secondary));
                }
            } else {
                String customizeIconUrlLight = textExtraStruct.getCustomizeIconUrlLight();
                if (customizeIconUrlLight == null || customizeIconUrlLight.length() == 0) {
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f4));
                }
            }
        }
        C1110204Ft c1110204Ft = new C1110204Ft(drawableMutate, LJIIIIZZ(context, textExtraStruct, z));
        if (Integer.valueOf(textExtraStruct.getCustomizeIconVerticalPosition()) != null && textExtraStruct.getCustomizeIconVerticalPosition() != 0) {
            customizeIconVerticalPosition = textExtraStruct.getCustomizeIconVerticalPosition();
        } else {
            customizeIconVerticalPosition = 1;
        }
        c1110204Ft.d = customizeIconVerticalPosition;
        if (Boolean.valueOf(textExtraStruct.getCustomizeCanHideIcon()) != null) {
            textExtraStruct.getCustomizeCanHideIcon();
        }
        if (Integer.valueOf(textExtraStruct.getCustomizeIconHorizontalPosition()) != null && textExtraStruct.getCustomizeIconHorizontalPosition() != 0) {
            customizeIconHorizontalPosition = textExtraStruct.getCustomizeIconHorizontalPosition();
        }
        c1110204Ft.e = customizeIconHorizontalPosition;
        textExtraStruct.setCustomSpan(c1110204Ft);
    }
}
