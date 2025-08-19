package com.tt.miniapp.debug.network;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* loaded from: classes52.dex */
public class MimeMatcher<T> {
    public final ArrayList<MimeMatcher<T>.MimeMatcherRule> mRuleMap = new ArrayList<>();

    public class MimeMatcherRule {
        public final boolean mHasWildcard;
        public final String mMatchPrefix;
        public final T mResultIfMatched;

        public T getResultIfMatched() {
            return this.mResultIfMatched;
        }

        public boolean match(String str) {
            if (!str.startsWith(this.mMatchPrefix)) {
                return false;
            }
            if (!this.mHasWildcard && str.length() != this.mMatchPrefix.length()) {
                return false;
            }
            return true;
        }

        public MimeMatcherRule(String str, T t2) {
            if (str.endsWith("*")) {
                this.mHasWildcard = true;
                this.mMatchPrefix = str.substring(0, str.length() - 1);
            } else {
                this.mHasWildcard = false;
                this.mMatchPrefix = str;
            }
            if (!this.mMatchPrefix.contains("*")) {
                this.mResultIfMatched = t2;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Multiple wildcards present in rule expression ");
            sb.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public void clear() {
        this.mRuleMap.clear();
    }

    public T match(String str) {
        int size = this.mRuleMap.size();
        for (int i = 0; i < size; i++) {
            MimeMatcher<T>.MimeMatcherRule mimeMatcherRule = this.mRuleMap.get(i);
            if (mimeMatcherRule.match(str)) {
                return mimeMatcherRule.getResultIfMatched();
            }
        }
        return null;
    }

    public void addRule(String str, T t2) {
        this.mRuleMap.add(new MimeMatcherRule(str, t2));
    }
}
