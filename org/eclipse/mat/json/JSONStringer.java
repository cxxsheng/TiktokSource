package org.eclipse.mat.json;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes21.dex */
public class JSONStringer {
    public final String indent;
    public final StringBuilder out;
    public final List<Scope> stack;

    public enum Scope {
        EMPTY_ARRAY,
        NONEMPTY_ARRAY,
        EMPTY_OBJECT,
        DANGLING_KEY,
        NONEMPTY_OBJECT,
        NULL
    }

    public JSONStringer array() {
        open(Scope.EMPTY_ARRAY, "[");
        return this;
    }

    public JSONStringer endArray() {
        close(Scope.EMPTY_ARRAY, Scope.NONEMPTY_ARRAY, "]");
        return this;
    }

    public JSONStringer endObject() {
        close(Scope.EMPTY_OBJECT, Scope.NONEMPTY_OBJECT, "}");
        return this;
    }

    public JSONStringer object() {
        open(Scope.EMPTY_OBJECT, "{");
        return this;
    }

    public JSONStringer() {
        this.out = new StringBuilder();
        this.stack = new ArrayList();
        this.indent = null;
    }

    private void newline() {
        if (this.indent == null) {
            return;
        }
        this.out.append("\n");
        for (int i = 0; i < this.stack.size(); i++) {
            this.out.append(this.indent);
        }
    }

    private Scope peek() throws JSONException {
        if (!this.stack.isEmpty()) {
            return this.stack.get(r1.size() - 1);
        }
        throw new JSONException("Nesting problem");
    }

    public String toString() {
        if (this.out.length() == 0) {
            return null;
        }
        return this.out.toString();
    }

    private void beforeKey() throws JSONException {
        Scope scopePeek = peek();
        if (scopePeek == Scope.NONEMPTY_OBJECT) {
            this.out.append(',');
        } else if (scopePeek != Scope.EMPTY_OBJECT) {
            throw new JSONException("Nesting problem");
        }
        newline();
        replaceTop(Scope.DANGLING_KEY);
    }

    private void beforeValue() throws JSONException {
        String str;
        if (this.stack.isEmpty()) {
            return;
        }
        Scope scopePeek = peek();
        if (scopePeek == Scope.EMPTY_ARRAY) {
            replaceTop(Scope.NONEMPTY_ARRAY);
            newline();
            return;
        }
        if (scopePeek == Scope.NONEMPTY_ARRAY) {
            this.out.append(',');
            newline();
        } else {
            if (scopePeek == Scope.DANGLING_KEY) {
                StringBuilder sb = this.out;
                if (this.indent == null) {
                    str = Constants.COLON_SEPARATOR;
                } else {
                    str = ": ";
                }
                sb.append(str);
                replaceTop(Scope.NONEMPTY_OBJECT);
                return;
            }
            if (scopePeek == Scope.NULL) {
            } else {
                throw new JSONException("Nesting problem");
            }
        }
    }

    private void replaceTop(Scope scope) {
        this.stack.set(r1.size() - 1, scope);
    }

    public JSONStringer key(String str) {
        if (str != null) {
            beforeKey();
            string(str);
            return this;
        }
        throw new JSONException("Names must be non-null");
    }

    public JSONStringer value(long j) throws JSONException {
        if (!this.stack.isEmpty()) {
            beforeValue();
            this.out.append(j);
            return this;
        }
        throw new JSONException("Nesting problem");
    }

    public JSONStringer(int i) {
        this.out = new StringBuilder();
        this.stack = new ArrayList();
        char[] cArr = new char[i];
        Arrays.fill(cArr, ' ');
        this.indent = new String(cArr);
    }

    public JSONStringer value(boolean z) throws JSONException {
        if (!this.stack.isEmpty()) {
            beforeValue();
            this.out.append(z);
            return this;
        }
        throw new JSONException("Nesting problem");
    }

    public JSONStringer value(double d) throws JSONException {
        if (!this.stack.isEmpty()) {
            beforeValue();
            this.out.append(JSONObject.numberToString(Double.valueOf(d)));
            return this;
        }
        throw new JSONException("Nesting problem");
    }

    private void string(String str) {
        this.out.append("\"");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\f') {
                if (cCharAt != '\r') {
                    if (cCharAt != '\"' && cCharAt != '/' && cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                this.out.append("\\b");
                                break;
                            case '\t':
                                this.out.append("\\t");
                                break;
                            case '\n':
                                this.out.append("\\n");
                                break;
                            default:
                                if (cCharAt <= 31) {
                                    this.out.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                                    break;
                                } else {
                                    this.out.append(cCharAt);
                                    break;
                                }
                        }
                    } else {
                        StringBuilder sb = this.out;
                        sb.append('\\');
                        sb.append(cCharAt);
                    }
                } else {
                    this.out.append("\\r");
                }
            } else {
                this.out.append("\\f");
            }
        }
        this.out.append("\"");
    }

    public JSONStringer value(Object obj) {
        if (!this.stack.isEmpty()) {
            if (obj instanceof JSONArray) {
                ((JSONArray) obj).writeTo(this);
                return this;
            }
            if (obj instanceof JSONObject) {
                ((JSONObject) obj).writeTo(this);
                return this;
            }
            beforeValue();
            if (obj != null && !(obj instanceof Boolean) && obj != JSONObject.NULL) {
                if (obj instanceof Number) {
                    this.out.append(JSONObject.numberToString((Number) obj));
                    return this;
                }
                string(obj.toString());
                return this;
            }
            this.out.append(obj);
            return this;
        }
        throw new JSONException("Nesting problem");
    }

    public JSONStringer open(Scope scope, String str) {
        if (this.stack.isEmpty() && this.out.length() > 0) {
            throw new JSONException("Nesting problem: multiple top-level roots");
        }
        beforeValue();
        this.stack.add(scope);
        this.out.append(str);
        return this;
    }

    public JSONStringer close(Scope scope, Scope scope2, String str) {
        Scope scopePeek = peek();
        if (scopePeek != scope2 && scopePeek != scope) {
            throw new JSONException("Nesting problem");
        }
        this.stack.remove(r1.size() - 1);
        if (scopePeek == scope2) {
            newline();
        }
        this.out.append(str);
        return this;
    }
}
